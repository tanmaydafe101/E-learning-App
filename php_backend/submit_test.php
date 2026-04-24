<?php
require 'config.php';
header('Content-Type: application/json');

/*
Input JSON Example:
{
   "test_id": 1,
   "student_id": 5,
   "answers": [
       {"question_id": 1, "selected_option": "B"},
       {"question_id": 2, "selected_option": "D"}
   ]
}
*/
if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $data = json_decode(file_get_contents('php://input'), true);
    
    $test_id = $data['test_id'] ?? '';
    $student_id = $data['student_id'] ?? '';
    $answers = $data['answers'] ?? [];
    
    if (empty($test_id) || empty($student_id) || empty($answers)) {
        echo json_encode(["status" => "error", "message" => "Test ID, student ID, and answers are required"]);
        exit();
    }
    
    // fetch correct answers
    $stmt = $conn->prepare("SELECT id, correct_answer, marks FROM questions WHERE test_id = ?");
    $stmt->bind_param("i", $test_id);
    $stmt->execute();
    $result = $stmt->get_result();
    
    $q_map = [];
    while ($row = $result->fetch_assoc()) {
        $q_map[$row['id']] = $row;
    }
    
    $score = 0;
    $total_max = 0;
    foreach ($q_map as $qid => $q) {
        $total_max += $q['marks'];
    }
    
    foreach ($answers as $ans) {
        $qid = $ans['question_id'];
        if (isset($q_map[$qid])) {
            if (strtoupper($ans['selected_option']) == strtoupper($q_map[$qid]['correct_answer'])) {
                $score += $q_map[$qid]['marks'];
            }
        }
    }
    
    $percentage = ($total_max > 0) ? ($score / $total_max) * 100 : 0;
    
    $ins = $conn->prepare("INSERT INTO results (test_id, student_id, score, percentage) VALUES (?, ?, ?, ?)");
    $ins->bind_param("iiid", $test_id, $student_id, $score, $percentage);
    
    if ($ins->execute()) {
        echo json_encode([
            "status" => "success", 
            "message" => "Test evaluated", 
            "result" => [
                "score" => $score,
                "total" => $total_max,
                "percentage" => round($percentage, 2)
            ]
        ]);
    } else {
        echo json_encode(["status" => "error", "message" => "Failed to save results: " . $conn->error]);
    }
}
?>
