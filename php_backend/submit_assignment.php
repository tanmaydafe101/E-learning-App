<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $student_id = $_POST['student_id'] ?? '';
    $assignment_id = $_POST['assignment_id'] ?? '';

    if (empty($student_id) || empty($assignment_id)) {
        echo json_encode(["status" => "error", "message" => "Student ID and Assignment ID are required"]);
        exit();
    }

    $file_path = null;
    if (isset($_FILES['submission_file']) && $_FILES['submission_file']['error'] == UPLOAD_ERR_OK) {
        $upload_dir = "uploads/submissions/";
        if (!is_dir($upload_dir)) mkdir($upload_dir, 0777, true);
        
        $filename = time() . "_" . basename($_FILES["submission_file"]["name"]);
        $target_file = $upload_dir . $filename;
        if (move_uploaded_file($_FILES["submission_file"]["tmp_name"], $target_file)) {
            $file_path = $target_file;
        } else {
            echo json_encode(["status" => "error", "message" => "Failed to move uploaded file"]);
            exit();
        }
    } else {
        echo json_encode(["status" => "error", "message" => "Submission file missing"]);
        exit();
    }

    $stmt = $conn->prepare("INSERT INTO submissions (assignment_id, student_id, file_path) VALUES (?, ?, ?)");
    $stmt->bind_param("iis", $assignment_id, $student_id, $file_path);

    if ($stmt->execute()) {
        echo json_encode(["status" => "success", "message" => "Assignment submitted successfully"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Database error: " . $conn->error]);
    }
    $stmt->close();
}
?>
