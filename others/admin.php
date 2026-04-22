<?php
include "config.php";
$result = $conn->query("SELECT * FROM bookings ORDER BY id DESC");
?>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - Royal Cuts</title>
    <link rel="stylesheet" href="admin.css">
</head>
<body>

<div class="admin-container">
    <h1>💈 Royal Cuts - Admin Dashboard</h1>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Phone</th>
            <th>Service</th>
            <th>Date</th>
        </tr>

        <?php
        while($row = $result->fetch_assoc()) {
            echo "<tr>
                    <td>{$row['id']}</td>
                    <td>{$row['name']}</td>
                    <td>{$row['phone']}</td>
                    <td>{$row['service']}</td>
                    <td>{$row['booking_date']}</td>
                  </tr>";
        }
        $conn->close();
        ?>
    </table>
</div>

</body>
</html>