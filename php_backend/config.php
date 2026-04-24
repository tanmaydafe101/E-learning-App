<?php
$host = "localhost";
$username = "root";  // default XAMPP username
$password = "";      // default XAMPP password
$db_name = "elearning";

$conn = new mysqli($host, $username, $password, $db_name);

if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}
?>
