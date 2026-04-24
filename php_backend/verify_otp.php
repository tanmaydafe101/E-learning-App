<?php
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $input_otp = $_POST['otp'] ?? '';
    $hash = $_POST['hash'] ?? '';

    if (empty($input_otp) || empty($hash)) {
        echo json_encode(["status" => "error", "message" => "OTP and Hash are required"]);
        exit();
    }

    if (password_verify($input_otp, $hash)) {
        echo json_encode(["status" => "success", "message" => "OTP Verified successfully"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Invalid OTP"]);
    }
}
?>
