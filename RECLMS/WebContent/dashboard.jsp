<%-- <%@ include file="validateToken.jsp" %> --%>
<%@page import="dto.EmployeeDTO"%>
<%@page import="dao.EmployeeDAO"%>
<%@page import="java.time.Year"%>
<%@page import="dto.LeaveBalanceDTO"%>
<%@page import="dao.LeaveBalanceDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>


</style>

</head>
<body>

<%

String username=(String)session.getAttribute("empno");

EmployeeDAO employeeDAO=new EmployeeDAO();

EmployeeDTO employee=employeeDAO.getEmployeeById(username);



%>

<!-- <div class="page-wrapper"> -->
  <jsp:include page="./static/head.jsp"></jsp:include>
  <jsp:include page="./static/navbar.jsp"></jsp:include>

  <div class="">
     <div class="card round p-5">	
     <!-- <div class="card round p-5 custom-height"> -->
      <h1 class="text-center momo-trust-display-regular">
 		 REC Leave Management System
	  </h1>
      
      <!-- <h3 class="text-center">Dashboard</h3> -->
      
      <div class="row text-center mb-4">
      	 
      	 
      	 
  <!-- Employee Info Card -->
  <div class="col-md-6">
    <div class="card bg-light shadow-sm mb-3 h-100	">
      <div class="card-body text-left">
        <h5><b>Employee Information</b></h5>
        <p><strong>Employee Code:</strong> <%=employee.getEmpCode() %></p>
        <p><strong>Name:</strong> <%=employee.getEmployeeName() %></p>
        <p><strong>Gender:</strong> <%=employee.getGender() %></p>
        <p><strong>Division:</strong> <%=employee.getDivision() %></p>
        <p><strong>Designation:</strong> <%=employee.getDesignation() %></p>
        <p><strong>Post Name:</strong><%=employee.getPostName() %></p>
        <p><strong>Email:</strong> <%=employee.getEmailAddress() %></p>
        <p><strong>Mobile No:</strong> <%=employee.getMobileNo() %></p>
      </div>
    </div>
  </div>

  <!-- Manager Info Card -->
  <div class="col-md-6">
    <div class="card bg-light shadow-sm mb-6 h-100	">
      <div class="card-body text-left">
        <h5><b>Reporting Officer Information</b></h5>
        <p><strong>Reporting Officer Name:</strong> <%=employee.getManagerName() %></p>
        <p><strong>Reporting Officer Code:</strong> <%=employee.getManagerEmpCode() %></p>
        <p><strong>Reporting Offier Email:</strong> <%=employee.getManagerEmail() %></p>
        <p><strong>Reporting Officer Mobile No:</strong> <%=employee.getManagerMobileNo() %></p>
        
        
        
        <h5><b>Pictorial View</b></h5>
        <br>
        
        <div class="d-flex">
      <!--   <div class="col-md-6 ">
            <canvas id="barChart" class="h-100"></canvas>
        </div> -->
        
                <div class="col-md-6 mx-auto">
            <canvas id="pieChart"></canvas>
        </div>
        </div>
      </div>
    </div>
  </div>

      	 
      	 
      </div>
      
      
      <div class="row text-center mb-4">
		  <div class="col-md-3">
		    <div class="card bg-light shadow-sm">
		      <div class="card-body">
		        <h5>EL Balance</h5>
		        <h3>
			        <%
			        
			        LeaveBalanceDAO leaveBalanceDAO=new LeaveBalanceDAO();
			        int currentYear = Year.now().getValue();

			        LeaveBalanceDTO leaveBalanceDTO=leaveBalanceDAO.getLeaveBalance(username, 1, currentYear);
			    	if(leaveBalanceDTO!=null){
			        	out.print(leaveBalanceDTO.getClosingBalance());
			    	}else{
			    		
			    		out.print("0");
			    	}
			        
			        
			        %>
		        </h3>
		      </div>
		    </div>
		  </div>
		  <div class="col-md-3">
		    <div class="card bg-light shadow-sm">
		      <div class="card-body">
		        <h5>HPL Balance</h5>
		        <h3>
		        
		        	<%
			        
			

			        LeaveBalanceDTO leaveCLBalanceDTO=leaveBalanceDAO.getLeaveBalance(username, 2, currentYear);
		        	
		        	if(leaveCLBalanceDTO!=null){
			        	out.print(leaveCLBalanceDTO.getClosingBalance());
		        	}else{
		        		out.print("0");
		        	}
			        
			        
			        %>
		        
		        </h3>
		      </div>
		    </div>
		  </div>
		  <div class="col-md-3">
		    <div class="card bg-light shadow-sm">
		      <div class="card-body">
		        <h5>CL Balance</h5>
		        <h3>
		        
		        	<%
			        
			

			        LeaveBalanceDTO leaveHPLBalanceDTO=leaveBalanceDAO.getLeaveBalance(username, 3, currentYear);
		        	
		        	if(leaveHPLBalanceDTO!=null){
			        	out.print(leaveHPLBalanceDTO.getClosingBalance());
		        	}else{
		        		
		        		out.print("0");
		        	}
			        
			        
			        %>
		        
		        </h3>
		      </div>
		    </div>
		  </div>
		  <div class="col-md-3">
		    <div class="card bg-light shadow-sm">
		      <div class="card-body">
		        <h5>RH Balance</h5>
		        <h3>
		        
		        	<%
			        
			

			        LeaveBalanceDTO leaveRHBalanceDTO=leaveBalanceDAO.getLeaveBalance(username, 4, currentYear);
		        	
		        	if(leaveRHBalanceDTO!=null){
			        	out.print(leaveRHBalanceDTO.getClosingBalance());
		        	}else{
		        		out.print("0");
		        	}
			        
			        
			        %>
		        
		        </h3>
		      </div>
		    </div>
		  </div>
		</div>
		
		
		
<%


    LeaveBalanceDTO leaveELBalanceDTO = leaveBalanceDAO.getLeaveBalance(username, 1, currentYear);


    double elD = (leaveELBalanceDTO != null) ? leaveELBalanceDTO.getClosingBalance() : 0;
    double hplD = (leaveHPLBalanceDTO != null) ? leaveHPLBalanceDTO.getClosingBalance() : 0;
    double clD = (leaveCLBalanceDTO != null) ? leaveCLBalanceDTO.getClosingBalance() : 0;
    double rhD = (leaveRHBalanceDTO != null) ? leaveRHBalanceDTO.getClosingBalance() : 0;
    
  int el= (int)Math.round(elD);
  int hpl= (int)Math.round(hplD);
  int cl= (int)Math.round(clD);
  int rh= (int)Math.round(rhD);
%>

<!-- <div class="container mt-5">
    <h1 class="text-center mb-4">Leave Dashboard</h1>

    Chart Section
    <div class="row">
        <div class="col-md-6">
            <canvas id="barChart"></canvas>
        </div>
        <div class="col-md-6">
            <canvas id="pieChart"></canvas>
        </div>
    </div>
</div> -->

<script>
    // Data from JSP variables
    const leaveLabels = ['Earned Leave (EL)', 'Half Pay Leave (HPL)', 'Casual Leave (CL)', 'Restricted Holiday (RH)'];
    const leaveData = [<%= el %>, <%= hpl %>, <%= cl %>, <%= rh %>];

    // Bar Chart
    new Chart(document.getElementById('barChart'), {
        type: 'bar',
        data: {
            labels: leaveLabels,
            datasets: [{
                label: 'Leave Balance',
                data: leaveData,
                backgroundColor: ['#4e73df', '#1cc88a', '#36b9cc', '#f6c23e']
            }]
        },
        options: {
            responsive: true,
            plugins: {
                title: {
                    display: true,
                    text: 'Leave Balance by Type'
                }
            }
        }
    });

    // Pie Chart
    new Chart(document.getElementById('pieChart'), {
        type: 'pie',
        data: {
            labels: leaveLabels,
            datasets: [{
                data: leaveData,
                backgroundColor: ['#4e73df', '#1cc88a', '#36b9cc', '#f6c23e']
            }]
        },
        options: {
            responsive: true,
            plugins: {
                title: {
                    display: true,
                    text: 'Leave Distribution'
                }
            }
        }
    });
</script>
		
      
      
      
    </div>
  </div>
<!-- </div> -->
  <jsp:include page="./static/foot.jsp"></jsp:include>
<!-- </div> -->

</body>
</html>