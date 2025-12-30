<%-- <!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Admin Connect</title>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <!-- Bootstrap & Font Awesome -->
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.1/css/all.min.css">
  <style>
    body {
      font-family: 'Segoe UI', sans-serif;
      background-color: #f4f6f9;
    }
    .navbar-brand img {
      max-height: 70px;
      max-width: 200px;
      padding: 5%;
      background: white;
    }
    #sidebar-wrapper {
      width: 270px;
      background: linear-gradient(to right, #1f60b0, #1f60b0);
      color: white;
      min-height: 100vh;
    }
    .list-group-item {
      background: transparent;
      color: white;
      border: none;
      font-weight: 500;
    }
    .list-group-item:hover {
      background-color: rgba(255, 255, 255, 0.1);
    }
    .card.bg-warning {
      font-size: 0.85rem;
      box-shadow: 0 2px 6px rgba(0,0,0,0.15);
    }
    #page-content-wrapper {
      flex-grow: 1;
      padding: 20px;
    }
    
    
    .myBg {
  /* background-image: url('img/design/bg3.jpg'); */
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;

  border-radius: 10px;
}



input[type="datetime-local"] {
  pointer-events: auto;
  z-index: 1;
  background-color: #fff;
  position: relative;
}
    
    
    /* Disable interaction */
.overlay {
  pointer-events: none;
}

/* Enable interaction */
input[type="datetime-local"] {
  pointer-events: auto;
}

.list-group-item {
  border-bottom: 1px solid #e0e0e0;
  padding: 12px 16px;
  font-size: 15px;
  //color: #333;
  text-decoration: none;
}

.list-group-item:hover {
  background-color: #007bff; /* Bootstrap primary blue */
  color: #fff;
}



.list-group-item:last-child {
  border-bottom: none;
}

.list-group-item i {
  margin-right: 8px;
}

  </style>
</head>
<body class="myBg">

<nav class="navbar navbar-expand-lg navbar-light bg-light">
  <div class="container-fluid d-flex justify-content-between align-items-center w-100">
    
    <!-- Left: Logo -->
    <a class="navbar-brand" href="#">
      <img src="img/reclogo.png" alt="REC Logo" class="img-fluid">
    </a>

    <!-- Center: Heading -->
    <div class="mx-auto text-center">
      <!-- <h4 id="custmHead" class="mb-0">Common Request Portal</h4> -->
      <h2 class="fw-bold text-primary custmHead">REC Attendance Portal</h2>
 
      <!-- <p class="text-muted">Unified gateway for all admin requests</p> -->
      
    </div>

    <!-- Right: Emp No -->
    <div class="card p-2 text-dark">
      <div class="card-body p-1 text-center">
        <span>Emp No:</span>
        <strong><%= session.getAttribute("empno") %></strong>
      </div>
    </div>

  </div>
</nav>

<!-- Main Wrapper -->
<div class="d-flex" id="wrapper">

  <!-- Sidebar -->
  
  <!--
  <div id="sidebar-wrapper">
    <div class="list-group list-group-flush mt-3">
      <%
   //     String loginType = (String) session.getAttribute("logintype");
     //   if ("user".equalsIgnoreCase(loginType)) {
      %>
        <a href="dashboard.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-home"></i> Home</a>
        <a href="idCardRequest.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="far fa-id-card"></i> ID Card</a>
        <a href="taxiRequest.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-car"></i> Official Vehicle</a>
        <a href="boardRoomRequest.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-door-open"></i> Board Room Booking</a>
        <a href="visitingCardRequest.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-user-tag"></i> Visiting Card Creation</a>
        <a href="rubberStampRequest.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-stamp"></i> Rubber Stamp</a>
        <a href="tasklist.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-tasks"></i> Tasklist</a>
        <a href="request_history.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-history"></i> History</a>
        <a href="Logout.jsp" class="list-group-item text-white bg-danger"><i class="fas fa-power-off"></i> Sign Out</a>
      <%
       // } else if ("admin".equalsIgnoreCase(loginType)) {
      %>
        <a href="fetchAll.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-check-circle"></i> Approved Requests</a>
        <a href="fetchAllPending.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-hourglass-half"></i> Pending Requests</a>
        <a href="listEmployee.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-users"></i> All Employees</a>
        <a href="addEmployee.jsp?token=<%= session.getAttribute("sessiontoken") %>" class="list-group-item"><i class="fas fa-users"></i> Add Employee</a>
        <a href="Logout.jsp" class="list-group-item text-danger"><i class="fas fa-power-off"></i> Sign Out</a>
      <%
       // }
      %>
    </div>
    </div>
-->

	<div id="sidebar-wrapper">
  <div class="list-group list-group-flush mt-3">
    <%
      String loginType = (String) session.getAttribute("logintype");
      String token = (String) session.getAttribute("sessiontoken");
      if ("user".equalsIgnoreCase(loginType) ||"backdate".equalsIgnoreCase(loginType) ) {
    %>
      <a href="dashboard.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-home"></i> Home</a>
      <a href="idCardRequest.jsp?token=<%= token %>" class="list-group-item"><i class="far fa-id-card"></i> ID Card</a>
      <a href="taxiRequest.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-car"></i> Official Vehicle</a>
      <a href="boardRoomRequest.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-door-open"></i> Board Room Booking</a>
      <a href="visitingCardRequest.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-user-tag"></i> Visiting Card Creation</a>
      <a href="rubberStampRequest.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-stamp"></i> Rubber Stamp</a>
      <a href="tasklist.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-tasks"></i> Tasklist</a>
      <a href="request_history.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-history"></i> History</a>
      <a href="Logout.jsp" class="list-group-item text-white bg-danger"><i class="fas fa-power-off"></i> Sign Out</a>
    <%
      } else if ("admin".equalsIgnoreCase(loginType)) {
    %>
      <a href="dashboardadmin.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-home"></i> Home</a>
      <a href="fetchAll.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-check-circle"></i> Approved Requests</a>
      <a href="fetchAllPending.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-hourglass-half"></i> Pending Requests</a>
      <a href="listEmployee.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-users"></i> All Employees</a>
      <a href="addEmployee.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-user-plus"></i> Add Employee</a>
      <a href="Logout.jsp" class="list-group-item text-white bg-danger"><i class="fas fa-power-off"></i> Sign Out</a>
    <%
      } else if ("adminhr".equalsIgnoreCase(loginType)) {
    %>
       <a href="dashboardadmin.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-home"></i> Home</a>
       <a href="listEmployee.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-users"></i> All Employees</a>
       <a href="addEmployee.jsp?token=<%= token %>" class="list-group-item"><i class="fas fa-user-plus"></i> Add Employee</a>
       <a href="Logout.jsp" class="list-group-item text-white bg-danger"><i class="fas fa-power-off"></i> Sign Out</a>
    <%}else if(loginType.equalsIgnoreCase("Employee")){ %>
    
        <a href="dashboard.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-home"></i> Home
		</a>
		
		<a href="holidays.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-calendar-alt"></i> List of Holidays
		</a>
		
		<a href="leaveCard.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-calendar-alt"></i> Leave Card 
		</a> 
		
		
		<a href="applyLeave.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-file-signature"></i> Apply Leave
		</a>
		
		<a href="tasklist.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-tasks"></i> Tasklist
		</a>
		
		<a href="audit_trail.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i> Audit Trail
		</a>
		
		<a href="Logout.jsp" class="list-group-item text-white bg-danger">
		  <i class="fas fa-sign-out-alt"></i> Sign Out
		</a>
    
    
    
    <%}else if(loginType.equalsIgnoreCase("HR")){ %>
    	<a href="addEmployee.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i>Add New Employee
		</a>
    
    	<a href="addEmployee.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i>Add New Employee
		</a>
    
    
    
    	<a href="giveLeaveCredit.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i>Give Leave Credit
		</a>
    
    	<a href="Logout.jsp" class="list-group-item text-white bg-danger">
		  <i class="fas fa-sign-out-alt"></i> Sign Out
		</a>
    
    
    <%} %>
    
  </div>
</div>



    <!-- Page Content -->
    <div id="page-content-wrapper" style="flex-grow:1; padding:20px;">
 --%>
 
 
 
 <div id="mySidebar" class="sidebar">
        <div class="sidebar-header">
            <!-- <h3>REC LMS</h3> -->
            <h3>
                <a class="navbar-brand" href="#">
			      <img src="img/reclogo.png" alt="REC Logo" class="img-fluid">
			    </a>
            </h3>
            <button class="toggle-btn" onclick="toggleNav()">
                <i class="fas fa-bars"></i>
            </button>
        </div>
 <!--        <a href="#"><i class="fas fa-home"></i> <span>Home</span></a>
        <a href="#"><i class="fas fa-chart-line"></i> <span>Dashboard</span></a>
        <a href="#"><i class="fas fa-user"></i> <span>Profile</span></a>
        <a href="#"><i class="fas fa-envelope"></i> <span>Messages</span></a>
        <a href="#"><i class="fas fa-cog"></i> <span>Settings</span></a> -->
        
        
        
        <%
        String token = (String) session.getAttribute("sessiontoken");
        String loginType = (String) session.getAttribute("logintype");
         
        
         if(loginType.equalsIgnoreCase("Employee")){ %>
    
        <a href="dashboard.jsp?token=<%= token %>" >
		  <i class="fas fa-home"></i><span> Home</span>
		</a>
		
		<a href="holidays.jsp?token=<%= token %>" >
		  <i class="fas fa-calendar-alt"></i><span> List of Holidays</span>
		</a>
		
		<a href="leaveCard.jsp?token=<%= token %>" >
		  <i class="fas fa-calendar-alt"></i><span> Leave Card </span>
		</a> 
		
		
		<a href="applyLeave.jsp?token=<%= token %>">
		  <i class="fas fa-file-signature"></i> <span>Apply Leave</span>
		</a>
		
		<a href="tasklist.jsp?token=<%= token %>" >
		  <i class="fas fa-tasks"></i><span> Tasklist</span>
		</a>
		
		<a href="leaveHistory.jsp?token=<%= token %>">
		  <i class="fas fa-clipboard-list"></i> <span>Request History</span>
		</a>
		
		<a href="approvedList.jsp?token=<%= token %>">
		  
		<i class="fas fa-check me-2"></i>
		  <span>
		    Approved Leaves<br>
		    <small class="text-muted">(By You)</small>
		  </span>
		  
		</a>
		
		
<%-- 		<a href="audit_trail.jsp?token=<%= token %>">
		  <i class="fas fa-clipboard-list"></i> <span>Audit Trail</span>
		</a> --%>
		
		<a href="Logout.jsp" class="list-group-item text-white bg-danger">
		  <i class="fas fa-sign-out-alt"></i><span> Sign Out</span>
		</a>
    
    
    
    <%}else if(loginType.equalsIgnoreCase("HR")){ %>
    	<a href="addEmployee.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i><span>Add New Employee</span>
		</a>
    
    	<a href="employeeMaster.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i><span>List Employee</span>
		</a>
    
    
    
    	<a href="giveLeaveCredit.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i><span>Give Leave Credit<br>(Pro Rata Basis)</span>
		</a>
		
		<a href="MannualLeaveCredit.jsp?token=<%= token %>" class="list-group-item">
		  <i class="fas fa-clipboard-list"></i><span>Leave Credit<br>(Automatic Triggers)</span>
		</a>
		
    
    	<a href="Logout.jsp" class="list-group-item text-white bg-danger">
		  <i class="fas fa-sign-out-alt"></i> <span>Sign Out</span>
		</a>
    
    
    <%} %>
        
        
 </div>
 
     <div id="main">
 
 