<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    $test_id = $_GET['test_id'] ?? null;
    
    if ($test_id) {
        $stmt = $conn->prepare("SELECT * FROM tests WHERE id = ?");
        $stmt->bind_param("i", $test_id);
        $stmt->execute();
        $test = $stmt->get_result()->fetch_assoc();
        
        if ($test) {
            $q_stmt = $conn->prepare("SELECT id, test_id, question, option_a, option_b, option_c, option_d, marks FROM questions WHERE test_id = ?");
            $q_stmt->bind_param("i", $test_id);
            $q_stmt->execute();
            $result = $q_stmt->get_result();
            $questions = [];
            while ($row = $result->fetch_assoc()) {
                $questions[] = $row;
            }
            $test['questions'] = $questions;
            echo json_encode(["status" => "success", "test" => $test]);
        } else {
            echo json_encode(["status" => "error", "message" => "Test not found"]);
        }
    } else {
        $sql = "SELECT t.*, u.name as teacher_name FROM tests t JOIN users u ON t.teacher_id = u.id ORDER BY t.created_at DESC";
        $result = $conn->query($sql);
        $tests = [];
        while ($row = $result->fetch_assoc()) {
            $tests[] = $row;
        }
        echo json_encode(["status" => "success", "tests" => $tests]);
    }
}
?>
