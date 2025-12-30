<%-- <%@ include file="validateToken.jsp" %> --%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.SQLException"%>
<%@page import="connection.ConnectionManager"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

</head>
<body>

<div class="page-wrapper">
  <jsp:include page="./static/head.jsp"></jsp:include>
  <jsp:include page="./static/navbar.jsp"></jsp:include>

  <div class="">
  
   <!-- <div class="card round p-5"> -->
   <div class="card round p-5 custom-height">
  
   <%
  String message = (String) request.getAttribute("message");
  String type = (String) request.getAttribute("type"); // expected values: "success", "warning", "error"
  if (message != null && type != null) {
  %>
<script>
  swal({
      title: "<%= type.equals("success") ? "Success!" : type.equals("warning") ? "Warning!" : "Error!" %>",
      text: "<%= message %>",
      icon: "<%= type %>"
  }).then(function() {
      window.location.href = "<%= request.getRequestURI() %>";
  });
</script>
<%
  }
%>
  
    
      <h1 class="text-center momo-trust-display-regular">Leave Credit</h1>
      <form action="./LeaveCredit" method="post" class="p-4	">
  <!-- <h4>Add Leave Balance</h4> -->
  <div class="mb-3">
    <label>Employee ID<span class="text-danger">*</span>
    </label>
    <input type="text" name="emp_id" class="form-control" required>
  </div>
  <div class="mb-3">
    <label>Leave Type <span class="text-danger">*</span>
    </label>
    <select name="leave_type_id" class="form-control" required>
    
    		  <option value="" selected disabled>--Select--</option>
      		  <%
     		  Connection connection=null;            
              String query="SELECT * FROM lms.leave_types";
        	  try {
        			connection = ConnectionManager.getLeaveConnection();
        			PreparedStatement stmt = connection.prepareStatement(query);
        			ResultSet rs = stmt.executeQuery();
    	   			while(rs.next()){
    	   				%>
    	   				       <option value="<%=rs.getString("leave_type_id") %>"><%=rs.getString("name") %></option>
    	   				<%
    	   			}
        		} catch (SQLException e) {
        			System.out.println("Error in fetchin LMS->Leave Type");
        			e.printStackTrace();
        		}
               %>
    </select>
  </div>
  <div class="mb-3">
    <label>Year<span class="text-danger">*</span>
    </label>
    <input type="number" name="year" class="form-control" value="2025" required>
  </div>
  <div class="mb-3">
    <label>Opening Balance<span class="text-danger">*</span>
    </label>
    <input type="number" step="0.01" name="opening_balance" class="form-control" required>
  </div>
  <div class="mb-3">
    <label>Used<span class="text-danger">*</span>
    </label>
    <input type="number" step="0.01" name="used" class="form-control" value="0.00" required>
  </div>
  <button type="submit" class="btn btn-primary">Add Balance</button>
</form>
  
    </div>
  </div>
  
  
  </div>

  <jsp:include page="./static/foot.jsp"></jsp:include>
<script>




$(document).ready(function() {
	
	
	
	

/*
	$('#leave_duration').on('change', function () 
		{
		let leave_duration=document.getElementById("leave_duration").value;
	 	if(leave_duration=="Full"){  $('#half_day_section').hide();
        	 		$('#half_day').val('');
	 	}
	 	else if(leave_duration="Half")
	 		 {
	 		 		$('#half_day_section').show();
	 		 }
	 	}
	
	);

*/
	
            
	
/*
		    var empCode =document.getElementById("emp_id_session").value;

            $.ajax({
                url: "EmployeeServlet", 
                type: "GET",
                data: { empCode: empCode },
                dataType: "json",
                success: function(response) {
                	
                	console.log(response);
                	
                	document.getElementById("emp_id").value=response.empCode;
                	document.getElementById("emp_name").value=response.employeeName;
                	let leaveType=document.getElementById("leave_type").value;
                	document.getElementById("approve_by").value=response.managerEmpCode;
                	
                	
                	
                	
                	if(leaveType==="2"){
                		
                		alert("HPL Selected! !!");
                	}
                	
                	document.getElementById("location").value=response.division;
                	
                	
                    
                },
                error: function(xhr, status, error) {
                    $('#message').text('Error: ' + xhr.responseText);
                }
            });

	
            
        });


*/
</script>

</body>
</html>