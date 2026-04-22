<?php
include "config.php";

if ($_SERVER["REQUEST_METHOD"] == "POST") {

    $name = $_POST['name'];
    $phone = $_POST['phone'];
    $service = $_POST['service'];
    $date = $_POST['date'];

    if(empty($name) || empty($phone) || empty($service) || empty($date)){
        echo "Please fill all fields!";
        exit();
    }

    $stmt = $conn->prepare("INSERT INTO bookings (name, phone, service, booking_date) VALUES (?, ?, ?, ?)");
    $stmt->bind_param("ssss", $name, $phone, $service, $date);

    if ($stmt->execute()) {
        echo "<h2>Booking Successful! 💈</h2>";
        echo "<a href='index.php'>Go Back</a>";
    } else {
        echo "Error: " . $stmt->error;
    }

    $stmt->close();
}

$conn->close();
?>