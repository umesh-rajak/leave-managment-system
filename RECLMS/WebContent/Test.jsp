


<html>
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Custom Sidebar</title>
  <!-- <link rel="icon" type="image/png" href="back.jpg"/> -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />
  <!-- <link rel="stylesheet" href="toggle.css"> -->
  <style>
  
  < :root {
  --background: #2c3e50;
  --navbar-width: 240px;
  --navbar-width-min: 80px;
}

html,
body {
  margin: 0;
  background: #9c88ff;
  overflow: hidden;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
}

#nav-bar {
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  width: var(--navbar-width);
  background: #18283b;
  border-right: 6px solid #9c88ff;
  border-radius: 0 16px 16px 0;
  display: flex;
  flex-direction: column;
  color: #f5f6fa;
  user-select: none;
  overflow: hidden;
  transition: width 0.3s;
  z-index: 100;
}

#nav-bar.collapsed {
  width: 83px;
}

#nav-bar hr {
  margin: 0;
  position: relative;
  left: 16px;
  width: calc(100% - 32px);
  border: none;
  border-top: solid 2px #2c3e50;
}

.collapsed hr {
  display: none;
}

#nav-bar a {
  color: inherit;
  text-decoration: none;
}

#nav-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16px;
}

#nav-title {
  font-size: 1.5rem;
  font-weight: bold;
  display: flex;
  align-items: center;
  gap: 10px;
  margin-left: 11px;
  white-space: nowrap;
  transition: opacity 0.3s;
}

.collapsed #nav-title {
  opacity: 0;
}

.collapsed .nav-button span {
  display: none;
}

.toggle-btn {
  font-size: 1.25rem;
  cursor: pointer;
  background: none;
  border: none;
  color: #f5f6fa;
}

#nav-content {
  flex: 1;
  width: 100%;
  background: #18283b;
  position: relative;
}

#nav-content-highlight {
  position: absolute;
  padding-left: 8px;
  padding-right: 8px;
  width: calc(100% - 16px);
  height: 54px;
  background: #9c88ff;
  border-radius: 14px 0 0 14px;
  transition: top 0.2s;
  z-index: 0;
  top: 0px;
}

#nav-content-highlight:before,
#nav-content-highlight:after {
  content: "";
  position: absolute;
  right: 0;
  width: 32px;
  height: 32px;
  border-radius: 50%;
}

#nav-content-highlight:before {
  bottom: 100%;
  box-shadow: 16px 16px #9c88ff;
}

#nav-content-highlight:after {
  top: 100%;
  box-shadow: 16px -16px #9c88ff;
}

.nav-button {
  position: relative;
  padding-left: 16px;
  height: 54px;
  display: flex;
  align-items: center;
  color: #bbd2f0;
  direction: ltr;
  cursor: pointer;
  z-index: 1;
  transition: color 0.2s;
}

.nav-button span {
  margin-left: 0;
  transition: opacity 1s;
}

.nav-button .fas {
  min-width: 3rem;
  font-size: 1.2rem;
  text-align: center;
}

.nav-button:hover {
  background: none;
  color: inherit;
}

.nav-button.active {
  background: #9c88ff;
  color: #18283b;
  border-radius: 14px 0 0 14px;
}

#hamburger {
  display: none;
  position: fixed;
  top: 1vw;
  left: 1vw;
  font-size: 1.5rem;
  background: transparent;
  color: #bbd2f0;
  padding: 10px;
  border-radius: 8px;
  cursor: pointer;
  z-index: 200;
}

.collapsed ~ #hamburger {
  display: block;
}
  
  
  </style>
  

</head>

<body>
  <div id="nav-bar">
    <div id="nav-header">
      <a id="nav-title" href="#"><i class="fab fa-codepen"></i> NAVBAR</a>
      <button class="toggle-btn" onclick="toggleSidebar()">&times;</button>
    </div>

    <hr>

    <div id="nav-content">
      <div class="nav-button active"><i class="fas fa-palette"></i><span>Your Work</span></div>
      <div class="nav-button"><i class="fas fa-images"></i><span>Assets</span></div>
      <div class="nav-button"><i class="fas fa-thumbtack"></i><span>Pinned Items</span></div>
      <div class="nav-button"><i class="fas fa-heart"></i><span>Following</span></div>
      <div class="nav-button"><i class="fas fa-chart-line"></i><span>Trending</span></div>
      <div class="nav-button"><i class="fas fa-fire"></i><span>Challenges</span></div>
      <div class="nav-button"><i class="fas fa-magic"></i><span>Spark</span></div>
      <div class="nav-button"><i class="fas fa-gem"></i><span>Codepen Pro</span></div>

      <div id="nav-content-highlight"></div>
    </div>
  </div>

  <div id="hamburger" onclick="toggleSidebar()">
    <i class="fas fa-bars"></i>
  </div>

  <script>
    function toggleSidebar() {
      document.getElementById('nav-bar').classList.toggle('collapsed');
    }
    const buttons = document.querySelectorAll('.nav-button');
    const highlight = document.getElementById('nav-content-highlight');
    buttons.forEach((btn, index) => {
      btn.addEventListener('click', () => {
        // Remove existing active class
        buttons.forEach(b => b.classList.remove('active'));
        // Add to clicked
        btn.classList.add('active');
        // Move highlight
        highlight.style.top = `calc(${index} * 54px + 5px)`;
      });
    });
    // Set initial highlight to first button
    highlight.style.top = `calc(0 * 54px + 5px)`;
  </script>
</body>

</html>