

        <div id="preloader">
            <i class="circle-preloader"></i>
            <img src="img/reclogo.png" alt="">
        </div> 
        
        
        
             <%
       			String getToken = request.getParameter("token");
                if(getToken == null || getToken.trim().isEmpty()) {
                    out.println("<center><div class='alert alert-danger' role='alert'>Invalid Request !</div></center>");
                    response.sendRedirect("index.jsp");
                    return;
                }else {
                    String sessionToken = session.getAttribute("sessiontoken")!=null?(String)session.getAttribute("sessiontoken"):"";
                    if(!getToken.equals(sessionToken)) {
                        out.println("<center><div class='alert alert-danger' role='alert'>Invalid Request !</div></center>");
                        response.sendRedirect("index.jsp");
                        return;
                    }
                }
                %>
        
        

<div class="header-section">
    <nav class="navbar navbar-expand-lg navbar-light bg-light" id="custm-nav">
        <a class="navbar-brand" href="dashboard.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" style="background:#FFFFFF;padding:0.5%;">
            <img src="img/reclogo.png" class="img-fluid border border-warning" alt="REC Logo">
        </a>
        <h4 class="mr-auto" id="custmHead"></h4>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent"
            aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
   
    </nav>


<!--     <nav class="navbar navbar-expand-lg navbar-light bg-light" style="padding:0px" id="custm-nav">
        <div class="collapse navbar-collapse my-2 my-lg-0 ml-md-auto" style="background-color:#faa61a; border-top:1px solid white" id="navbarSupportedContent">
            <ul class="navbar-nav ml-md-auto">
                <li class="nav-item active"><a class="nav-link" href="#">Home</a></li>
                <li class="nav-item active"><a class="nav-link" href="#">Add New Entry</a></li>
                <li class="nav-item active"><a class="nav-link" href="#">Report</a></li>
            </ul>
        </div>
    </nav> -->
    
    <div class="d-flex" id="wrapper" >
    <!-- Sidebar -->
    <div class="bg-warning border-right pt-5" id="sidebar-wrapper" style="width: 250px;height:auto; background:linear-gradient(to right, #1f60b0, #1f60b0);">
        <div class="sidebar-heading text-white text-center font-weight-bold mt-5" style="background-color:#faa61a; border-bottom:1px solid white; ">Menu</div>
       <div class="list-group list-group-flush pt-5">
<%--     <a href="dashboard.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-home"></i> &nbsp; Home
    </a>
    <a href="idCardRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="far fa-id-card"></i> &nbsp; ID Card
    </a>
    <a href="taxiRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-car"></i> &nbsp; Official Vehicle
    </a>
    <a href="boardRoomRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-door-open"></i> &nbsp; Board Room Booking
    </a>
    <a href="visitingCardRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-user-tag"></i> &nbsp; Visitor Card Creation
    </a> 

    
    <a href="tasklist.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-stamp"></i> &nbsp; Tasklist
    </a>--%>
    
    
    <a href="fetchAll.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-stamp"></i> &nbsp; View All--Approved Requests
    </a>
    
    <a href="fetchAllPending.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-stamp"></i> &nbsp; View All--Pending Requests
    </a>
    <a href="listEmployee.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-stamp"></i> &nbsp; List of All Employee
    </a>
    
    
    
    
    <a href="Logout.jsp" class="list-group-item list-group-item-action bg-danger text-white">
        <i class="fas fa-power-off"></i> &nbsp; Sign Out
    </a>
</div>
    </div>

    <!-- Page Content -->
    <div id="page-content-wrapper" style="flex-grow:1; padding:20px;">
