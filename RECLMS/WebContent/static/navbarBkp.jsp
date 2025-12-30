
   
<!--         <div id="preloader">
            <i class="circle-preloader"></i>
            <img src="img/reclogo.png" alt="">
        </div> 
         -->
        
        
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
    <nav class="navbar navbar-expand-lg navbar-light bg-light " id="custm-nav">
        <a class="navbar-brand" href="dashboard.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" style="background:#FFFFFF;padding:0.5%;">
            <img src="img/reclogo.png" class="img-fluid border border-warning" alt="REC Logo">
        </a>
        <h4 class="mr-auto" id="custmHead"></h4>
        <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent"
            aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        
     <div class="card  bg-warn " style="border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.15); padding: 4px 10px; font-size: 0.85rem; display: inline-block; margin: 4px;">
	  <div class="card-body p-1 text-center">
	    <span style="font-weight: 500;">Emp No:</span>
	    <span style="font-weight: bold;"><%= session.getAttribute("empno") %></span>
	  </div>
	</div>
        
   
    </nav>


    
    <div class="d-flex mt-1 borderd"  id="wrapper" >
    
    
    
    <div class="border-right " id="sidebar-wrapper" style="width: 270px; background:linear-gradient(to right, #1f60b0, #1f60b0);" >
        
       <div class="list-group list-group-flush ">
    <%
    
    String loginType=(String)session.getAttribute("logintype");
    
    
    
    if(loginType.equalsIgnoreCase("user")){ %>
    
    <a href="dashboard.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	<br>
        <i class="fas fa-home"></i> &nbsp; Home
    </a>
    <a href="idCardRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	<br>
        <i class="far fa-id-card"></i> &nbsp; ID Card
    </a>
    <a href="taxiRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	<br>
        <i class="fas fa-car"></i> &nbsp; Official Vehicle
    </a>
    <a href="boardRoomRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	
        <i class="fas fa-door-open"></i> &nbsp; Board Room Booking
    </a>
    <a href="visitingCardRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	
        <i class="fas fa-user-tag"></i> &nbsp; Visiting Card Creation
    </a>
<!--     <a href="#" class="list-group-item list-group-item-action bg-warning text-white">
        <i class="fas fa-car-side"></i> &nbsp; Request for Official Vehicle
    </a> -->
 	<a href="rubberStampRequest.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
        <i class="fas fa-stamp"></i> &nbsp; Request for Rubber Stamp
    </a>
    
    <a href="tasklist.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	<br>
        <i class="fas fa-stamp"></i> &nbsp; Tasklist
    </a>
    
    
    <a href="request_history.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
    	<br>
        <i class="fas fa-stamp"></i> &nbsp; History
    </a>
    
    
    <a href="Logout.jsp" class="list-group-item list-group-item-action  love ">
    	<br>
        <i class="fas fa-power-off"></i> &nbsp; Sign Out
    </a>
   
   
     <%}
    
    if(loginType.equalsIgnoreCase("admin")){
    %> 
     
    <a href="fetchAll.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>"  class="list-group-item list-group-item-action   ">
        <i class="fas fa-stamp"></i> &nbsp;Approved Requests
    </a>
    
    <a href="fetchAllPending.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>"  class="list-group-item list-group-item-action   ">
        <i class="fas fa-stamp"></i> &nbsp;Pending Requests
    </a>
    <a href="listEmployee.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="list-group-item list-group-item-action   ">
        <i class="fas fa-stamp"></i> &nbsp; List of All Employee
    </a>
    
    
    
    
    <a href="Logout.jsp" class="list-group-item list-group-item-action  love ">
        <i class="fas fa-power-off"></i> &nbsp; Sign Out
    </a>
    
  
    <%} %>
    
</div>
    </div>

    <!-- Page Content -->
    <div id="page-content-wrapper" style="flex-grow:1; padding:20px;">
