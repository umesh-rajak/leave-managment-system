<%@page import="utility.RequestTypeUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, connection.ConnectionManager" %>
<%-- <%@ include file="validateToken.jsp" %> --%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
   <link rel="shortcut icon" href="img/reclogo.png">
    <title>Admin Connect</title>
    <link rel="shortcut icon" href="img/reclogo.png">
    <link href="css/bs5/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/bs5/dataTables.bootstrap5.min.css">
    <link rel="stylesheet" href="css/style.css">
    <script src="js/sweetalert.min.js"></script>

    <style>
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
		  height: 45px; /* Adjust height as needed */
		  vertical-align: middle;
		}
		
		.btn:hover{
		
		background:linear-gradient(to right, #1f60b0, #1f60b0);
		color:white!important;
		
		
		}
		
		.table-header-row {
		  background-color: #1f60b0!important;
		  color: white!important;
		  height: 45px!important; /* Adjust height as needed */
		  vertical-align: middle!important;
		}
		        
    </style>
</head>
<body>

<div class="page-wrapper">
  <div class="d-flex flex-column min-vh-100">

    <jsp:include page="./static/head.jsp" />
    <jsp:include page="./static/navbar.jsp" />


  <main class=" ">
  <!-- <div class="card round p-5"> -->
  <div class="card round p-5 custom-height">
        <h1 class="text-center">Approved Requests</h1>

        <table id="myTable"  class="table-striped table-bordered text-center w-100">
          <thead>
            <tr class="table-header-row ">
              <th class="text-center">Instance ID</th>
              <th class="text-center">Requested By</th>
              <th class="text-center">Request Date</th>
              <th class="text-center">Request Type</th>
              <th class="text-center">Status</th>
              <th class="text-center">Action</th>
            </tr>
          </thead>
          <tbody>
            <%
            
            String[][] requestTypes = {
            	    {"1", "Cartridge Management"},
            	    {"2", "ID Card Request Mgmt"},
            	    {"3", "Vehicle Booking Mgmt"},
            	    {"4", "Board Room Booking"},
            	    {"5", "Visitor Card Request Mgmt"},
            	    {"6", "Rubber Stamp Req Mgmt"}
            	};
            
              try (Connection conn = ConnectionManager.getRequestDBConnection();
                   CallableStatement cs = conn.prepareCall("{CALL GetAllApprovedRequests()}")) {

                  ResultSet rs = cs.executeQuery();

                  while (rs.next()) {
                      String requestId = rs.getString("request_id");
                      String requestedBy = rs.getString("requested_by");
                      String requestDate = rs.getString("request_date");
                      String status = rs.getString("current_status");
                      String workflow_id = rs.getString("workflow_id");
                      String requestType = rs.getString("request_type");
                      
                      //String requestType = RequestTypeUtil.getRequestTypeText(workflow_id);

                      // Optional: infer request type if you added it to the procedure
                /*       String requestType = "Unknown";
                      if (rs.getMetaData().getColumnLabel(1).equalsIgnoreCase("request_type")) {
                          requestType = rs.getString("request_type");
                      } */
            %>
            <tr>
            
            
            
            	 	<%
				    String url = "";
				    if (requestType.equalsIgnoreCase("ID Card Request")) {
				        url = "viewIDCard.jsp?token=" + session.getAttribute("sessiontoken")+"&requestId="+requestId ;
				    } else if (requestType.equalsIgnoreCase("Vehicle Request")) {
				    	url = "viewTaxyRequest.jsp?token=" + session.getAttribute("sessiontoken")+"&requestId="+requestId;
				        
				    } else if (requestType.equalsIgnoreCase("Boardroom Request")) {

				    	url = "viewBoardRoomRequest.jsp?token=" + session.getAttribute("sessiontoken")+"&requestId="+requestId;
				        
				    } else if (requestType.equalsIgnoreCase("Visiting Card Request")) {
				    	url = "viewVisitingCard.jsp?token=" + session.getAttribute("sessiontoken")+"&requestId="+requestId;
				        
				    }else if (requestType.equalsIgnoreCase("Stamp Request")) {
				    	url = "viewStampRequest.jsp?token=" + session.getAttribute("sessiontoken")+"&requestId="+requestId;
				        
				    }
				%>
				<td>
				<a href="<%= url %>">
				    <%= requestId %>
				</a>
				</td>
            
            
            
              <%-- <td><%= requestId %></td> --%>
              <td><%= requestedBy %></td>
              <td><%= requestDate %></td>
              <td><%= requestType %></td>
              <td><%= status %></td>
              <td>
              
              				<form action="InformUser" method="POST" class="d-flex align-items-center flex-nowrap gap-2">
									  <input type="hidden" name="requestId" value="<%=requestId %>" />
									  <input type="hidden" name="request_type" value="<%=requestType %>" />
									  <!-- <input type="hidden" name="action" value="Issued" /> -->
									 
									  <select name="action" class="form-select form-select-sm w-auto">
									    <option value="APPROVE">Approve</option>
									    <option value="REJECT">Reject</option>
									  </select>
									
									  <input type="text" name="remark" maxlegth="100" class="form-control form-control-sm w-auto" placeholder="Remark" />
									
									  <button type="submit" class="btn btn-success btn-sm stylish-btn">Submit</button>
							</form>
              
              
              </td>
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
  </div>
</div>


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