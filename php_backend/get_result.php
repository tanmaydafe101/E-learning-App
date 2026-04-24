<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    $student_id = $_GET['student_id'] ?? null;
    $test_id = $_GET['test_id'] ?? null; // Optional
    
    if ($student_id) {
        $sql = "SELECT r.*, t.title as test_title FROM results r JOIN tests t ON r.test_id = t.id WHERE r.student_id = ?";
        if ($test_id) {
            $sql .= " AND r.test_id = ?";
            $stmt = $conn->prepare($sql);
            $stmt->bind_param("ii", $student_id, $test_id);
        } else {
            $stmt = $conn->prepare($sql);
            $stmt->bind_param("i", $student_id);
        }
        
        $stmt->execute();
        $result = $stmt->get_result();
        $results = [];
        while ($row = $result->fetch_assoc()) {
            $results[] = $row;
        }
        
        echo json_encode(["status" => "success", "results" => $results]);
    } else {
         echo json_encode(["status" => "error", "message" => "Student ID is required"]);
    }
}
?>
