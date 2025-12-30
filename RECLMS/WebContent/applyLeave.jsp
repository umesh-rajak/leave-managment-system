<%-- <%@ include file="validateToken.jsp" %> --%>
<%@page import="java.time.Year"%>
<%@page import="dto.LeaveBalanceDTO"%>
<%@page import="dao.LeaveBalanceDAO"%>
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
  
  String username=(String)session.getAttribute("empno");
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
    
      <h1 class="text-center momo-trust-display-regular">Leave Application Form</h1>
      <form action="ApplyLeave" method="POST">
      
      	<input type="hidden" class="form-control" name="emp_id_session" id="emp_id_session" value="<%=(String)session.getAttribute("empno") %>" required>
      
        <div class="row mb-3">
          <div class="col-md-6">
            <label class="form-label">Employee Number <span class="text-danger">*</span></label>
            <input type="text" class="form-control" name="emp_id" id="emp_id" readonly required>
          </div>
          <div class="col-md-6">
            <label class="form-label">Employee Name <span class="text-danger">*</span></label>
            <input type="text" class="form-control" name="emp_name" id="emp_name" readonly required>
          </div>
        </div>

        <div class="row mb-3">
          <div class="col-md-6">
            <label class="form-label">Leave Type <span class="text-danger">*</span></label>
            <select class="form-control" name="leave_type" id="leave_type" required>
              <option value="">Select Leave Type</option>
              
              <%
              
              
     		  Connection connection=null;            
              
              String query="SELECT * FROM lms.leave_types";
        	  try {
        			connection = ConnectionManager.getLeaveConnection();
        			PreparedStatement stmt = connection.prepareStatement(query);
        			ResultSet rs = stmt.executeQuery();
    	   			while(rs.next()){
    	   				
    	   				String leaveTypeIdStr=rs.getString("leave_type_id");
    	   				
    	   				int leaveTypeId=Integer.parseInt(leaveTypeIdStr);
    	   				
    	   				%>
    	   				       <option value="<%=leaveTypeId %>">
    	   				       
    	   				       <%=rs.getString("name") %>
    	   				       <%
    	   				       int currentYear = Year.now().getValue();
    	   				       LeaveBalanceDAO leaveBalanceDAO=new LeaveBalanceDAO();
    	   				       
    	   				       LeaveBalanceDTO leaveBalanceDTO=leaveBalanceDAO.getLeaveBalance(username, leaveTypeId, currentYear);
    	   				       
    	   				       if(leaveBalanceDTO!=null){
    	   				       
    	   				       out.print("(Current Balance:"+leaveBalanceDTO.getClosingBalance()+")");
    	   				       
    	   				       }else if( leaveTypeId==5 ){
    	   				    	
    	   				    	   
    	   				    		LeaveBalanceDTO leaveBalanceDTO1=leaveBalanceDAO.getLeaveBalance(username, 2, currentYear);
    	   				    		//out.print("(Current Balance:"+Maths.floor(leaveBalanceDTO1.getClosingBalance()/2)+")");

									out.print("(Current Balance: " + Math.floor(leaveBalanceDTO1.getClosingBalance() / 2) + ")");

    	   				    	   
    	   				    	   
    	   				       }else{
    	   				    	   
    	   				    	out.print("(Current Balance:0)");
    	   				    	   
    	   				       }
    	   				       
    	   				       
    	   				       
    	   				       %></option>
    	   				<%
        	            
    	   			}
        			
        		} catch (SQLException e) {
        			System.out.println("Error in fetchin LMS->Leave Type");
        			e.printStackTrace();
        		}
              
              
              %>
              
              
              <!-- <option value="EL">Earned Leave</option>
              <option value="CL">Casual Leave</option>
              <option value="SL">Sick Leave</option> -->
            </select>
          </div>
          <div class="col-md-6">
            <label class="form-label">Location <span class="text-danger">*</span></label>
            <input type="text" class="form-control" name="location" id="location" required>
          </div>
        </div>

        <div class="row mb-3">
          <div class="col-md-6">
            <label class="form-label">From Date <span class="text-danger">*</span></label>
            <input type="date" class="form-control" name="dt_from" id="dt_from" required>
          </div>
          <div class="col-md-6">
            <label class="form-label">To Date <span class="text-danger">*</span></label>
            <input type="date" class="form-control" name="dt_to" id="dt_to" required>
          </div>
        </div>
        
        <div class="row mb-3">
    <div class="col-md-6" id="leave_duration_div">
        <label for="leave_duration" class="form-label">Leave Duration:</label>
        <select id="leave_duration" name="leave_duration" class="form-control">
            <option value="">--Select Duration--</option>
            <option value="Full">Full Day</option>
            <option value="Half">Half Day</option>
        </select>
    </div>

    <div class="col-md-6" id="half_day_section" >
        <label for="half_day" class="form-label">Select Half:</label>
        <select id="half_day" name="half_day" class="form-control">
            <option value="">--Select Half--</option>
            <option value="First">First Half</option>
            <option value="Second">Second Half</option>
        </select>
    </div>
</div>
        
	<!-- 	<div id="half_day_section" style="display:none; margin-top:10px;">
		    <label for="half_day" class="form-label">Select Half:</label>
		    <select id="half_day" name="half_day" class="form-control">
		        <option value="">--Select Half--</option>
		        <option value="First">First Half</option>
		        <option value="Second">Second Half</option>
		    </select>
		</div>
 -->
        

        <div class="mb-3">
          <label class="form-label">Purpose <span class="text-danger">*</span></label>
          <textarea class="form-control" name="purpose" id="purpose" rows="3" required></textarea>
        </div>

<!--         <div class="row mb-3">
          <div class="col-md-6">
            <label class="form-label">Approver ID <span class="text-danger">*</span></label>
            <input type="text" class="form-control" name="approve_by" id="approve_by" required>
          </div>
          <div class="col-md-6">
            <label class="form-label">Remarks</label>
            <input type="text" class="form-control" name="remarks" id="remarks">
          </div>
        </div> -->

        <div class="text-center mt-4">
          <button type="submit" class="btn btn-success px-4">Submit</button>
        </div>
      </form>
    </div>
  </div>
  
  
  </div>

  <jsp:include page="./static/foot.jsp"></jsp:include>
<script>


document.getElementById("dt_to").addEventListener("change", function () {
    const dtFrom = document.getElementById("dt_from").value;
    const dtTo = this.value;

    if (dtFrom && dtTo && new Date(dtFrom) > new Date(dtTo)) {
      //alert("Date To cannot be earlier than Date From.");
      
        swal({
	      title: "Warning!",
	      text: "Date To cannot be earlier than Date From.",
	      icon: "warning"
	  }).then(function() {
		  this.value = "";
	  });
      
      
     // Optionally clear the invalid date
    }
  });




$(document).ready(function() {
	
	$('#leave_type').on('change',function(){
		
		let leave_type=document.getElementById("leave_type").value;
		
		if(leave_type === '3'){
			
			document.getElementById("leave_duration_div").style.display="block";
			
			document.getElementById("half_day_section").style.display="block";
			
		}else{
			
			document.getElementById("leave_duration_div").style.display="none";
			document.getElementById("half_day_section").style.display="none";
			
		}
		
		
		
	});
	
	


	$('#leave_duration').on('change', function () {
		
		

    	let leave_duration=document.getElementById("leave_duration").value;
	 	if(leave_duration=="Full")
	 	{  
		 	 $('#half_day_section').hide();
	         $('#half_day').val('');
        }
	 	else if(leave_duration="Half"){   
	 		
	 		 $('#half_day_section').show();}
	
	    });

		    var empCode =document.getElementById("emp_id_session").value;

            $.ajax({
                url: "EmployeeServlet", // Adjust path based on your servlet mapping
                type: "GET",
                data: { empCode: empCode },
                dataType: "json",
                success: function(response) {
                	
                	console.log(response);
                	
                	document.getElementById("emp_id").value=response.empCode;
                	document.getElementById("emp_name").value=response.employeeName;
                	let leaveType=document.getElementById("leave_type").value;
                	/* document.getElementById("approve_by").value=response.managerEmpCode; */
                	
                	
                	
                	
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



</script>

</body>
</html>