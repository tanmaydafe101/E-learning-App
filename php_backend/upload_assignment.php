<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $teacher_id = $_POST['teacher_id'] ?? '';
    $title = $_POST['title'] ?? '';
    $description = $_POST['description'] ?? '';
    $deadline = $_POST['deadline'] ?? '';

    if (empty($teacher_id) || empty($title) || empty($deadline)) {
        echo json_encode(["status" => "error", "message" => "Teacher ID, title, and deadline are required"]);
        exit();
    }

    $file_path = null;
    if (isset($_FILES['assignment_file']) && $_FILES['assignment_file']['error'] == UPLOAD_ERR_OK) {
        $upload_dir = "uploads/assignments/";
        if (!is_dir($upload_dir)) mkdir($upload_dir, 0777, true);
        
        $filename = time() . "_" . basename($_FILES["assignment_file"]["name"]);
        $target_file = $upload_dir . $filename;
        if (move_uploaded_file($_FILES["assignment_file"]["tmp_name"], $target_file)) {
            $file_path = $target_file;
        }
    }

    $stmt = $conn->prepare("INSERT INTO assignments (title, description, deadline, teacher_id, file_path) VALUES (?, ?, ?, ?, ?)");
    $stmt->bind_param("sssis", $title, $description, $deadline, $teacher_id, $file_path);

    if ($stmt->execute()) {
        echo json_encode(["status" => "success", "message" => "Assignment uploaded successfully"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Database error: " . $conn->error]);
    }
    $stmt->close();
}
?>
