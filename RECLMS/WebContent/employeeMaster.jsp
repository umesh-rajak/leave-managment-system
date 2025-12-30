<%@page import="dto.EmployeeDTO"%>
<%@page import="dao.EmployeeDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.SQLException" %>


<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Printer Management</title>
    <link rel="shortcut icon" href="img/reclogo.png">

    <!-- Bootstrap 5 CSS -->
    <link href="css/bs5/bootstrap.min.css" rel="stylesheet">
    <!-- DataTables CSS -->
    <link rel="stylesheet" href="css/bs5/dataTables.bootstrap5.min.css">
    <!-- Custom CSS -->
    <link rel="stylesheet" href="css/style.css">
    <!-- SweetAlert -->
    <script src="js/sweetalert.min.js"></script>

    <style>
   /*      html, body {
            height: 100%;
            margin: 0;
            display: flex;
            flex-direction: column;
        }
        .content-wrapper {
            flex: 1;
        }
        td {
            padding: 12px 16px;
        }
        .btn-sm {
            font-size: 14px;
            padding: 5px 10px;
            border-radius: 6px;
        } */
        .table-responsive-wrapper {
    /* Ensures the container fills the available width of the screen/parent */
    width: 100%;
    /* Key part: adds a horizontal scrollbar only when the table content overflows */
    overflow-x: auto;
    /* Optional: Improves the visual look by collapsing cell borders */
    border-collapse: collapse;
}

#myTable {
    /* Ensures the table itself can grow beyond the container's width */
    width: auto;
    /* Often necessary to prevent automatic column stretching and allow overflow */
    min-width: 100%; 
}
    </style>
</head>
<body>

<%
    String errormsg = request.getParameter("msg");
    if (errormsg != null) {
%>
    <script>
        swal("<%= errormsg.replace("'", "\\'") %>", "", "success").then(() => {
            const url = new URL(window.location.href);
            url.searchParams.delete('msg');
            window.history.replaceState({}, document.title, url.toString());
            location.reload();
        });
    </script>
<%
    }
%>

<jsp:include page="./static/head.jsp" />
<jsp:include page="./static/navbar.jsp" />




<div class="content-wrapper">
<!-- <div class="card round p-5"> -->
<div class="card round p-5" style="width:100%!important;">

<h1 class="text-center momo-trust-display-regular">Employee List</h1>
<div class="table-responsive-wrapper">
    <table id="myTable" class="table table-striped table-bordered text-center">
        <thead>
            <tr style="background:#1f60b0;color:white;" >
                <th>EmpCode</th>
                <th>EmpName</th>
                <th>Division</th>
                <th>Designation</th>
                <th>PostName</th>
                <th>Mobile</th>
                <th>Email</th>
                <th>Gender</th>
                <th>ManagerDetails</th>
                <th>ManagerName</th>
                <th>ManagerEmail</th>
                <th>ManagerMobileNo</th>
                <th>Leave Card</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
        <%
            EmployeeDAO empObj = new EmployeeDAO();
            try {
                List<EmployeeDTO> empDataList = empObj.getAllEmployees();
                for (EmployeeDTO emp : empDataList) {
        %>
            <tr>
                <td><%= emp.getEmpCode() %></td>
                <td><%= emp.getEmployeeName() %></td>
                <td><%= emp.getDivision() %></td>
                <td><%= emp.getDesignation() %></td>
                <td><%= emp.getPostName() %></td>
                <td><%= emp.getMobileNo() %></td>
                <td><%= emp.getEmailAddress() %></td>
                <td><%= emp.getGender() %></td>
                <td><%= emp.getManagerEmpCode() %></td>
                <td><%= emp.getManagerName() %></td>
                <td><%= emp.getManagerEmail() %></td>
                <td><%= emp.getManagerMobileNo() %></td>
                
				<td>
				    <a href="leaveCardHR.jsp?empno=<%= emp.getEmpCode()%>">
				         View
				    </a>
				</td>

                
                
                </td>
                <td>
                    <button class="btn btn-warning btn-sm"
                        onclick="openEditModal(
                            '<%= emp.getEmpCode() %>',
                            '<%= emp.getEmployeeName().replace("'", "\\'") %>',
                            '<%= emp.getDivision().replace("'", "\\'") %>',
                            '<%= emp.getDesignation().replace("'", "\\'") %>',
                            '<%= emp.getPostName().replace("'", "\\'") %>',
                            '<%= emp.getMobileNo() %>',
                            '<%= emp.getEmailAddress().replace("'", "\\'") %>',
                            '<%= emp.getGender() %>',
                            '<%= emp.getManagerEmpCode() %>',
                            '<%= emp.getManagerName().replace("'", "\\'") %>',
                            '<%= emp.getManagerEmail().replace("'", "\\'") %>',
                            '<%= emp.getManagerMobileNo() %>'
                        )">
                        Edit
                    </button>
                </td>
                
                
            </tr>
        <%
                }
            } catch (SQLException e) {
                System.out.println("Error fetching employee data");
                e.printStackTrace();
            }
        %>
        </tbody>
    </table>
    </div>
    
        <div class="text-center my-4">
		  <a href="addEmployee.jsp?token=<%=(String)session.getAttribute("sessiontoken")%>" class="btn btn-primary btn-lg">
		    Add New Employee
		  </a>
	  </div>
    
</div>

<!-- Employee Edit Modal -->
<div class="modal fade" id="editModal" tabindex="-1" aria-labelledby="editModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-lg">
    <div class="modal-content">
      <form method="post" action="UpdateEmployee">
        <div class="modal-header">
          <h5 class="modal-title" id="editModalLabel">Edit Employee</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
        </div>
        <div class="modal-body">
          <input type="hidden" name="empCode" id="modal_empCode">
          <div class="row g-3">
            <div class="col-md-6"><label>Employee Name</label><input type="text" name="employeeName" id="modal_employeeName" class="form-control"></div>
            <div class="col-md-6"><label>Division</label><input type="text" name="division" id="modal_division" class="form-control"></div>
            <div class="col-md-6"><label>Designation</label><input type="text" name="designation" id="modal_designation" class="form-control"></div>
            <div class="col-md-6"><label>Post Name</label><input type="text" name="postName" id="modal_postName" class="form-control"></div>
            <div class="col-md-6"><label>Mobile No</label><input type="text" name="mobileNo" id="modal_mobileNo" class="form-control"></div>
            <div class="col-md-6"><label>Email Address</label><input type="email" name="emailAddress" id="modal_emailAddress" class="form-control"></div>
            <div class="col-md-6"><label>Gender</label><input type="text" name="gender" id="modal_gender" class="form-control"></div>
            <div class="col-md-6"><label>Manager EmpCode</label><input type="text" name="managerEmpCode" id="modal_managerEmpCode" class="form-control"></div>
            <div class="col-md-6"><label>Manager Name</label><input type="text" name="managerName" id="modal_managerName" class="form-control"></div>
            <div class="col-md-6"><label>Manager Email</label><input type="email" name="managerEmail" id="modal_managerEmail" class="form-control"></div>
            <div class="col-md-6"><label>Manager Mobile No</label><input type="text" name="managerMobileNo" id="modal_managerMobileNo" class="form-control"></div>
          </div>
        </div>
        <div class="modal-footer">
          <button type="submit" class="btn btn-success">Update</button>
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
        </div>
      </form>
      
  
      
      
      
    </div>
  </div>
  </div>
</div>

<jsp:include page="./static/foot.jsp" />

<!-- Bootstrap JS Bundle -->
<script src="css/bs5/bootstrap.bundle.min.js"></script>
<!-- DataTables JS -->
<script src="css/bs5/jquery.dataTables.min.js"></script>
<script src="css/bs5/dataTables.bootstrap5.min.js"></script>

<script>
  $(document).ready(function () {
    $('#myTable').DataTable({ pageLength: 10 });
  });

  function openEditModal(empCode, employeeName, division, designation, postName, mobileNo, emailAddress, gender, managerEmpCode, managerName, managerEmail, managerMobileNo) {
    document.getElementById('modal_empCode').value = empCode;
    document.getElementById('modal_employeeName').value = employeeName;
    document.getElementById('modal_division').value = division;
    document.getElementById('modal_designation').value = designation;
    document.getElementById('modal_postName').value = postName;
    document.getElementById('modal_mobileNo').value = mobileNo;
    
    document.getElementById('modal_emailAddress').value = emailAddress;
    document.getElementById('modal_gender').value = gender;
    document.getElementById('modal_managerEmpCode').value = managerEmpCode;
    document.getElementById('modal_managerName').value = managerName;
    document.getElementById('modal_managerEmail').value = managerEmail;
    document.getElementById('modal_managerMobileNo').value = managerMobileNo;

    const modal = new bootstrap.Modal(document.getElementById('editModal'));
    modal.show();
  }
</script>


</body>
</html>

    