<?php
use PHPMailer\PHPMailer\PHPMailer;
use PHPMailer\PHPMailer\Exception;

// Assuming PHPMailer is downloaded to the 'PHPMailer' folder inside 'php_backend'
require 'PHPMailer/src/Exception.php';
require 'PHPMailer/src/PHPMailer.php';
require 'PHPMailer/src/SMTP.php';

header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $email = $_POST['email'] ?? '';
    
    if (empty($email)) {
        echo json_encode(["status" => "error", "message" => "Email is required"]);
        exit();
    }

    // Generate random OTP
    $otp = rand(100000, 999999);

    $mail = new PHPMailer(true);

    try {
        $mail->isSMTP();
        $mail->Host       = 'smtp.gmail.com'; 
        $mail->SMTPAuth   = true;
        $mail->Username   = 'riddhidarne02@gmail.com'; 
        $mail->Password   = 'riddhi@123';    
        $mail->SMTPSecure = PHPMailer::ENCRYPTION_SMTPS;
        $mail->Port       = 465;

        $mail->setFrom('riddhidarne02@gmail.com', 'E-Learning System');
        $mail->addAddress($email);

        $mail->isHTML(true);
        $mail->Subject = 'OTP for Registration';
        $mail->Body    = "Your OTP code is: <b>$otp</b>";

        $mail->send();
        
        // Return hash of OTP for stateless verification without storing in DB
        $hash = password_hash($otp, PASSWORD_DEFAULT);
        
        echo json_encode(["status" => "success", "message" => "OTP sent successfully", "hash" => $hash]);
    } catch (Exception $e) {
        echo json_encode(["status" => "error", "message" => "Message could not be sent. Mailer Error: {$mail->ErrorInfo}"]);
    }
}
?>
