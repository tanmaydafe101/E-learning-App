<?php
require 'config.php';
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    $sql = "SELECT * FROM videos ORDER BY created_at DESC";
    $result = $conn->query($sql);
    $videos = [];
    while ($row = $result->fetch_assoc()) {
        $videos[] = $row;
    }
    echo json_encode(["status" => "success", "videos" => $videos]);
}
?>
