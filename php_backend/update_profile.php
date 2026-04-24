<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $email = $_POST['email'] ?? '';
    // these fields can be updated
    $name = $_POST['name'] ?? null;
    $phone = $_POST['phone'] ?? null;
    $dob = $_POST['dob'] ?? null;
    $user_id = $_POST['user_id'] ?? null;
    
    if (empty($email)) {
        echo json_encode(["status" => "error", "message" => "Email is required"]);
        exit();
    }

    // handle image upload if exists
    $profile_image = null;
    if (isset($_FILES['profile_image']) && $_FILES['profile_image']['error'] == UPLOAD_ERR_OK) {
        $upload_dir = "uploads/";
        if (!is_dir($upload_dir)) mkdir($upload_dir, 0777, true);
        
        $filename = time() . "_" . basename($_FILES["profile_image"]["name"]);
        $target_file = $upload_dir . $filename;
        if (move_uploaded_file($_FILES["profile_image"]["tmp_name"], $target_file)) {
            $profile_image = $target_file;
        }
    }

    $updates = [];
    $types = "";
    $params = [];

    if ($name !== null) { $updates[] = "name = ?"; $types .= "s"; $params[] = $name; }
    if ($phone !== null) { $updates[] = "phone = ?"; $types .= "s"; $params[] = $phone; }
    if ($dob !== null) { $updates[] = "dob = ?"; $types .= "s"; $params[] = $dob; }
    if ($user_id !== null) { $updates[] = "user_id = ?"; $types .= "s"; $params[] = $user_id; }
    if ($profile_image !== null) { $updates[] = "profile_image = ?"; $types .= "s"; $params[] = $profile_image; }

    if (empty($updates)) {
        echo json_encode(["status" => "error", "message" => "No fields to update"]);
        exit();
    }

    $sql = "UPDATE users SET " . implode(", ", $updates) . " WHERE email = ?";
    $types .= "s";
    $params[] = $email;

    $stmt = $conn->prepare($sql);
    $stmt->bind_param($types, ...$params);

    if ($stmt->execute()) {
        echo json_encode(["status" => "success", "message" => "Profile updated", "profile_image" => $profile_image]);
    } else {
        echo json_encode(["status" => "error", "message" => "Database error: " . $conn->error]);
    }
    $stmt->close();
}
?>
