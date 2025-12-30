<%@page import="dto.EmployeeDTO"%>
<%@page import="dao.EmployeeDAO"%>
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
		
		row {
		  background-color: #1f60b0!important;
		  color: white!important;
		  height: 45px!important;
		  vertical-align: middle!important;
		}
		        
    </style>
</head>
<body>
    <jsp:include page="./static/head.jsp" />
    <jsp:include page="./static/navbar.jsp" />


 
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

<main class="">
  <!-- <div class="card shadow-lg rounded p-4"> -->
  <div class="card round p-5 custom-height">
    <h1 class="text-center momo-trust-display-regular m-5">Incoming Request TaskList</h1>

    <div class="table-responsive">
      <table id="myTable" class="table table-hover table-bordered align-middle text-center">
        <thead class="">
          <tr>
            <th>Entry ID</th>
             <th>Leave Type</th>            
            <th>Requested By</th>
            <th>Date From</th>
            <th>Date To</th>
            <th>Leave Type</th>
            <th>Purpose</th>
            <th>Days</th>
            <th>Current Status</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          <%
            String currentUser = (String) session.getAttribute("empno");
            try (Connection conn = ConnectionManager.getRequestDBConnection()) {
              LeaveApplicationDAO leaveDAO = new LeaveApplicationDAO();
              List<LeaveApplicationDTO> listObj = leaveDAO.getAllLeaveApplicationsReportsTo(currentUser);

              for (LeaveApplicationDTO item : listObj) {
                int leaveTypeId = item.getLeaveTypeId();
                LeaveTypeDAO daoObj = new LeaveTypeDAO();
                LeaveTypeDTO leaveTypeDTO = daoObj.getLeaveTypeById(leaveTypeId);
          %>
          <tr>
            <td><%= item.getApplicationId() %></td>
            <td>
            	<%
            	out.print(leaveTypeDTO.getName());
            	%>
            </td>
            
            <td>
            <%
            
            EmployeeDAO empDaoObj=new EmployeeDAO();
            EmployeeDTO empDTO=empDaoObj.getEmployeeById(item.getEmpId());
            
            out.print(item.getEmpId()+" ("+empDTO.getEmployeeName()+")");
            
            
            
            %></td>
            <td><%= item.getDtFrom() %></td>
            <td><%= item.getDtTo() %></td>
            <td><%= leaveTypeDTO.getName() %></td>
            <td><%= item.getPurpose() %></td>
            <td><%= item.getDays() %></td>
            <td>
              <span class="badge  px-3 py-2 
                <%= "Approved".equalsIgnoreCase(item.getStatus()) ? "bg-success" : 
                     "Rejected".equalsIgnoreCase(item.getStatus()) ? "bg-danger" : 
                     "bg-warning text-dark" %>">
                <%= item.getStatus() %>
              </span>
            </td>
            <td>
  <form class="d-flex align-items-center gap-2" method="POST" action="ApproveRequest">
    <input type="hidden" name="requestId" value="<%= item.getApplicationId() %>" />
    <input type="hidden" name="request_type" value="<%=item.getLeaveTypeId() %>" />

    <select name="action" class="form-select form-select-sm w-auto">
      <option value="APPROVE">Approve</option>
      <option value="REJECT">Reject</option>
    </select>

    <input type="text" name="remark" maxlength="100" class="form-control form-control-sm w-auto" placeholder="Remark" />

    <button type="submit" class="btn btn-success btn-sm">Submit</button>
  </form>
</td>
          </tr>
          <%
              }
            } catch (Exception e) {
              out.println("<tr><td colspan='8'>Error loading incoming requests</td></tr>");
              e.printStackTrace();
            }
          %>
        </tbody>
      </table>
    </div>
    
    <%
    
      String token = (String) session.getAttribute("sessiontoken");
    
    %>
    
<%--     <div style="position: fixed; bottom: 20px; left: 0; width: 100%; text-align: center; background:white;font-weight:bold;">
    			<a href="approvedList.jsp?token=<%=token%>" class="">Leave Requests Approved By You</a>
	</div> --%>
    
  </div>
</main>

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