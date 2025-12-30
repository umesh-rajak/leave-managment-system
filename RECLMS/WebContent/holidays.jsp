<%@page import="java.util.Collections"%>
<%@page import="java.util.Comparator"%>
<%@page import="java.util.ArrayList"%>
<%@page import="dto.RestrictedHolidaysDTO"%>
<%@page import="dao.RestrictedHolidaysDAO"%>
<%@page import="dto.HolidaysDTO"%>
<%@page import="dao.HolidaysDAO"%>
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
		
		
		}
		
		.bg-light-green {
    background-color: #d4edda!important;
    color: #155724!important;
}
.bg-light-yellow {
    background-color: #fff3cd!important;
    color: #856404!important;
}
		        
    </style>
</head>
<body>
    <jsp:include page="./static/head.jsp" />
    <jsp:include page="./static/navbar.jsp" />
 <div class="page-wrapper"> 
  <!-- <div class="d-flex flex-column min-vh-100"> -->


	

<main>
  <div class="card round p-5">
  <!-- <div class="card round p-5 custom-height"> -->
    <h1 class="text-center momo-trust-display-regular m-5">Holidays</h1>

    <table class="table table-bordered table-striped">
      <thead>
        <tr class="table-header-row">
          <th>#</th>
          <th>Type</th>
          <th>Holiday</th>
          <th>Date</th>
          <th>Saka Date</th>
          <th>Day</th>
        </tr>
      </thead>
      <tbody>
        <%
          List<HolidaysDTO> fullList = new HolidaysDAO().getAllHolidays();
          List<RestrictedHolidaysDTO> restrictedList = new RestrictedHolidaysDAO().getAllRestrictedHolidays();

          // Combine and sort both lists by date
          List<Object[]> allHolidays = new ArrayList<>();

          for (HolidaysDTO h : fullList) {
            allHolidays.add(new Object[]{"Full", h.getSerialNumber(), h.getHolidayName(), h.getHolidayDate(), h.getSakaDate(), h.getDayOfWeek()});
          }

          for (RestrictedHolidaysDTO r : restrictedList) {
            allHolidays.add(new Object[]{"Restricted", r.getSerialNumber(), r.getHolidayName(), r.getHolidayDate(), r.getSakaDate(), r.getDayOfWeek()});
          }

          Collections.sort(allHolidays, new Comparator<Object[]>() {
            public int compare(Object[] a, Object[] b) {
              return a[3].toString().compareTo(b[3].toString()); // Compare by date
            }
          });

          int i=0;
          for (Object[] row : allHolidays) {
        	  
        	  i++;
            String type = (String) row[0];
            String bgColor = type.equals("Full") ? "#d4edda" : "#fff3cd"; // green or yellow
        %>
          <tr style="background-color: <%= bgColor %>;">
            <td class="<%= type.equals("Full") ? "bg-light-green" : "bg-light-yellow"%>"><%= i %></td>
           <td>
            <%-- <td class="<%= type.equals("Full") ? "bg-success text-white" : "bg-warning text-dark"%>"> --%>
             <%--  <span class="badge <%= type.equals("Full") ? "bg-success" : "bg-warning text-dark" %>"> --%>
                <%= type %>
              <!-- </span> -->
            </td>
             <td >	
            <%= row[2] %></td>
            <td><%= row[3] %></td>
            <td><%= row[4] %></td>
            <td><%= row[5] %></td>
          </tr>
        <%
          }
        %>
      </tbody>
    </table>
  </div>
</main>




  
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