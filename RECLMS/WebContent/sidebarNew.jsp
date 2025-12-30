<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<html>    
<head>
  <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modern Sidebar Menu with Internal Toggle</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
    
    
    </style>
    
</head>
<body>
<div id="mySidebar" class="sidebar">
        <div class="sidebar-header">
            <h3>Menu</h3>
            <button class="toggle-btn" onclick="toggleNav()">
                <i class="fas fa-bars"></i>
            </button>
        </div>
        <a href="#"><i class="fas fa-home"></i> <span>Home</span></a>
        <a href="#"><i class="fas fa-chart-line"></i> <span>Dashboard</span></a>
        <a href="#"><i class="fas fa-user"></i> <span>Profile</span></a>
        <a href="#"><i class="fas fa-envelope"></i> <span>Messages</span></a>
        <a href="#"><i class="fas fa-cog"></i> <span>Settings</span></a>
    </div>

    <div id="main">
        <h2>Modern Sidebar with Internal Toggle</h2>
        <p>The toggle button is  inside the sidebar at the top. Click it to expand or collapse the sidebar.</p>
    </div>
    <script>
    
    function toggleNav() {
        const sidebar = document.getElementById("mySidebar");
        const main = document.getElementById("main");
        sidebar.classList.toggle("closed");
        if (window.innerWidth <= 768) {
            sidebar.classList.toggle("open");
        }
    }
    
    </script>
    
</body>

</html>

