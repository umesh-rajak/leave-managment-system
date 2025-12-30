<%@page import="dto.LeaveApplicationWithAuditDTO"%>
<%@page import="dao.LeaveApplicationWithAuditDAO"%>
<%@page import="dto.LeaveAuditDTO"%>
<%@page import="dao.LeaveAuditDAO"%>
<%@page import="dao.LeaveTypeDAO"%>
<%@page import="dto.LeaveTypeDTO"%>
<%@page import="dto.LeaveApplicationDTO"%>
<%@page import="java.util.List"%>
<%@page import="dao.LeaveApplicationDAO"%>
<%@page import="utility.RequestTypeUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, connection.ConnectionManager" %>
<%-- <%@ include file="validateToken.jsp" %> --%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
   <link rel="shortcut icon" href="img/reclogo.png">
    <title>REC LMS</title>
    <link rel="shortcut icon" href="img/reclogo.png">
    <link href="css/bs5/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/bs5/dataTables.bootstrap5.min.css">
    <link rel="stylesheet" href="css/style.css">
    <script src="js/sweetalert.min.js"></script>

    <style>
    /*
        td { padding: 12px 16px; }
        .btn-sm { font-size: 14px; padding: 5px 10px; border-radius: 6px; }
        .stylish-btn {
            font-weight: 600;
            padding: 5px 10px;
            border-radius: 6px;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }
        .stylish-btn:hover {
            background-color: #198754;
            transform: scale(1.05);
        }
        
        .table-header-row {
		  background-color: #1f60b0;
		  color: white;
		  height: 45px;
		  vertical-align: middle;
		}
		
		.btn:hover{
		
		background:linear-gradient(to right, #1f60b0, #1f60b0);
		color:white!important;
		
		
		}*/
		
		.table-header-row {
	/* 	  background-color: #1f60b0!important;
		  color: white!important; */
		  height: 45px!important;
		  vertical-align: middle!important;
		}
		        
    </style>
</head>
<body>
    <jsp:include page="./static/head.jsp" />
    <jsp:include page="./static/navbar.jsp" />
<!-- <div class="page-wrapper"> -->
  <!-- <div class="d-flex flex-column min-vh-100"> -->




  <main class="  ">
  
<div class="card round p-5 custom-height">

  
        <h1 class="text-center momo-trust-display-regular">History</h1>

        <table id="myTable"  class="table-striped table-bordered text-center w-100">
          <thead>
            <tr class="table-header-row ">
            
            	<!-- <th class="text-center">Entry ID</th>
            	<th class="text-center">Employee ID </th>
				<th class="text-center">Details</th>
				<th class="text-center">Action </th>
				<th class="text-center">Performed By</th>
				<th class="text-center">Performed At</th> -->
				
				  <th class="text-center">Application ID</th>
				  <th class="text-center">Leave Type</th>
				  <th class="text-center">From Date</th>
				  <th class="text-center">To Date</th>
				  <th class="text-center">Total Days</th>
				  <th class="text-center">Status</th>
				  <th class="text-center">Applied On</th>
				  <th class="text-center">Sent To</th>
				  <!-- <th class="text-center">Remarks</th> -->
				</tr>
				
          </thead>
          <tbody>
            <%
	
            String currentUser=(String)session.getAttribute("empno");
            
              try (Connection conn = ConnectionManager.getRequestDBConnection()) {
            	  LeaveAuditDAO leaveAuditDAO=new LeaveAuditDAO();
            	  
            	  
            	  int performedBy=Integer.parseInt(currentUser);
            	  List<LeaveAuditDTO
            	  > listObj=leaveAuditDAO.getAuditsByPerformedBy(performedBy);
            	  
            	  LeaveApplicationWithAuditDAO leaveApplnAuditDAO=new LeaveApplicationWithAuditDAO();
            	  
            	  List<LeaveApplicationWithAuditDTO> leaveApplnAuditDTOList=leaveApplnAuditDAO.getLeaveApplicationsWithAudit(currentUser);
            	  
            	  
            /* 	  for(LeaveAuditDTO item:listObj){ */
            	
            	for(LeaveApplicationWithAuditDTO item:leaveApplnAuditDTOList){
            	
           
            %>
            <tr>
             
           
		           <td><%=item.getApplication().getApplicationId() %></td>
		           <td><%
		           
		           	int leaveTypeId=item.getApplication().getLeaveTypeId();
		            LeaveTypeDAO leaveTypeDAO=new LeaveTypeDAO();
		            LeaveTypeDTO leaveTypeDTO=leaveTypeDAO.getLeaveTypeById(leaveTypeId);
		            out.print(leaveTypeDTO.getName());
		           
		            %></td>
		           <td><%=item.getApplication().getDtFrom() %></td>
		           <td><%=item.getApplication().getDtTo() %></td>
		        
		           <td><%=item.getApplication().getDays() %></td>
		           <td><%=item.getApplication().getStatus() %></td>
		            <td><%=item.getApplication().getAppliedOn() %></td>
		            <td><%=item.getApplication().getSentTo() %></td>
		            <%-- <td><%=item.getApplication().getAppliedOn() %></td> --%>
		        
        
            </tr>
            <%
            	  }
              } catch (Exception e) {
                  out.println("<tr><td colspan='5'>Error loading approved requests</td></tr>");
                  e.printStackTrace();
              }
            %>
          </tbody>
        </table>
      </div>
    </main>
  <!-- </div> -->
<!-- </div> -->


<script src="css/bs5/bootstrap.bundle.min.js"></script>
<script src="css/bs5/jquery.dataTables.min.js"></script>
<script src="css/bs5/dataTables.bootstrap5.min.js"></script>
<script>
/*   $(document).ready(function () {
    $('#myTable').DataTable({ pageLength: 10 });
  }); */
  
  $(document).ready(function () {
	  $('#myTable').DataTable({
	    dom: 'Bfrtip',
	    pageLength: 10,
	    buttons: [
	      'copyHtml5',
	      'excelHtml5',
	      'csvHtml5',
	      'pdfHtml5',
	      'print'
	    ] 
	  });
	});
  
</script>
<jsp:include page="./static/foot.jsp" />

</body>
</html>