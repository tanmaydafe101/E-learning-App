<?php
require 'config.php';
header('Content-Type: application/json');

/*
Expected Input (JSON POST):
{
   "title": "Maths Test 1",
   "teacher_id": 2,
   "total_marks": 10,
   "questions": [
      {
         "question": "1 + 1?",
         "option_a": "1",
         "option_b": "2",
         "option_c": "3",
         "option_d": "4",
         "correct_answer": "B",
         "marks": 1
      }
   ]
}
*/

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $data = json_decode(file_get_contents('php://input'), true);
    
    $title = $data['title'] ?? '';
    $teacher_id = $data['teacher_id'] ?? '';
    $total_marks = $data['total_marks'] ?? 0;
    $questions = $data['questions'] ?? [];

    if (empty($title) || empty($teacher_id) || empty($questions)) {
        echo json_encode(["status" => "error", "message" => "Title, teacher ID, and questions are required"]);
        exit();
    }

    $conn->begin_transaction();
    try {
        $stmt = $conn->prepare("INSERT INTO tests (title, teacher_id, total_marks) VALUES (?, ?, ?)");
        $stmt->bind_param("sii", $title, $teacher_id, $total_marks);
        $stmt->execute();
        $test_id = $stmt->insert_id;
        $stmt->close();

        $q_stmt = $conn->prepare("INSERT INTO questions (test_id, question, option_a, option_b, option_c, option_d, correct_answer, marks) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
        foreach ($questions as $q) {
            $q_stmt->bind_param("issssssi", 
                $test_id, 
                $q['question'], 
                $q['option_a'], 
                $q['option_b'], 
                $q['option_c'], 
                $q['option_d'], 
                $q['correct_answer'], 
                $q['marks']
            );
            $q_stmt->execute();
        }
        $q_stmt->close();
        
        $conn->commit();
        echo json_encode(["status" => "success", "message" => "Test created successfully"]);
    } catch (Exception $e) {
        $conn->rollback();
        echo json_encode(["status" => "error", "message" => "Failed to create test: " . $e->getMessage()]);
    }
}
?>
