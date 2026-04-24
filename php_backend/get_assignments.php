<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    // Optionally filter by teacher_id
    $teacher_id = $_GET['teacher_id'] ?? null;
    $sql = "SELECT a.*, u.name as teacher_name FROM assignments a JOIN users u ON a.teacher_id = u.id ORDER BY a.created_at DESC";
    if ($teacher_id) {
        $sql = "SELECT a.*, u.name as teacher_name FROM assignments a JOIN users u ON a.teacher_id = u.id WHERE a.teacher_id = ? ORDER BY a.created_at DESC";
        $stmt = $conn->prepare($sql);
        $stmt->bind_param("i", $teacher_id);
    } else {
        $stmt = $conn->prepare($sql);
    }
    
    $stmt->execute();
    $result = $stmt->get_result();
    $assignments = [];
    while ($row = $result->fetch_assoc()) {
        $assignments[] = $row;
    }
    
    echo json_encode(["status" => "success", "assignments" => $assignments]);
    $stmt->close();
}
?>
