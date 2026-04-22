<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Royal Cuts Barbershop</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="n1.css">
</head>
<body>

<header>
    <div class="logo">💈 Royal Cuts</div>
    <nav>
        <ul id="menu">
            <li><a href="#home">Home</a></li>
            <li><a href="#services">Services</a></li>
            <li><a href="#booking">Booking</a></li>
        </ul>
        <div class="hamburger" onclick="toggleMenu()">☰</div>
    </nav>
</header>

<section id="home" class="hero">
    <h1>Sharp Style. Clean Cuts.</h1>
    <p>Professional barbershop for modern men</p>
    <a href="#booking" class="btn">Book Now</a>
</section>

<section id="services" class="services">
    <h2>Our Services</h2>
    <div class="service-box">
        <h3>Haircut</h3>
        <p>$20 - Modern & Classic Styles</p>
    </div>
    <div class="service-box">
        <h3>Beard Trim</h3>
        <p>$15 - Sharp & Clean Finish</p>
    </div>
    <div class="service-box">
        <h3>VIP Package</h3>
        <p>$40 - Haircut + Beard + Wash</p>
    </div>
</section>

<section id="booking" class="booking">
    <h2>Book Appointment</h2>

    <!-- IMPORTANT: id added for JS -->
    <form id="bookingForm" action="book.php" method="POST">
        <input type="text" name="name" id="name" placeholder="Your Name" required>
        <input type="tel" name="phone" id="phone" placeholder="Phone Number" required>

        <select name="service" id="service" required>
            <option value="">Select Service</option>
            <option value="Haircut">Haircut</option>
            <option value="Beard Trim">Beard Trim</option>
            <option value="VIP Package">VIP Package</option>
        </select>

        <input type="date" name="date" id="date" required>

        <button type="submit" class="btn">Book Now</button>
    </form>

    <p id="message"></p>
</section>

<footer>
    <p>© 2026 Royal Cuts Barbershop | All Rights Reserved</p>
</footer>

<script src="n1.js"></script>
</body>
</html>