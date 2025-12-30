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
       /*  html, body {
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
        }
        
          body {
      background-color: #f8f9fa;
    }
    .form-container {
      max-width: 800px;
      margin: 40px auto;
      background: #fff;
      padding: 30px;
      border-radius: 8px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
    } */
        
        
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



<!-- <div class="content-wrapper mt-5 mb-5"> -->
<jsp:include page="./static/head.jsp"></jsp:include>
<jsp:include page="./static/navbar.jsp"></jsp:include>


  <main class="  ">
  <!-- <div class="card round p-5"> -->
  <div class="card round p-5 custom-height">
  <!-- <div class="form-container"> -->
    <h1 class="text-center momo-trust-display-regular ">Add New Employee</h1>
    <form method="post" action="InsertEmployee">
      <div class="row g-3">
        <div class="col-md-6">
          <label>EmpCode<span class="text-danger">*</span></label>
          <input type="text" name="empCode" class="form-control" required>
        </div>
        <div class="col-md-6">
          <label>Employee Name<span class="text-danger">*</span></label>
          <input type="text" name="employeeName" class="form-control" required>
        </div>
        <div class="col-md-6">
          <label>Division</label>
          <input type="text" name="division" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Designation</label>
          <input type="text" name="designation" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Post Name</label>
          <input type="text" name="postName" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Mobile No</label>
          <input type="text" name="mobileNo" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Email Address</label>
          <input type="email" name="emailAddress" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Gender</label>
          <select name="gender" class="form-select">
            <option value="">Select</option>
            <option value="Male">Male</option>
            <option value="Female">Female</option>
            <option value="Other">Other</option>
          </select>
        </div>
        <div class="col-md-6">
          <label>Manager EmpCode</label>
          <input type="text" name="managerEmpCode" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Manager Name</label>
          <input type="text" name="managerName" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Manager Email</label>
          <input type="email" name="managerEmail" class="form-control">
        </div>
        <div class="col-md-6">
          <label>Manager Mobile No</label>
          <input type="text" name="managerMobileNo" class="form-control">
        </div>
      </div>

      <div class="mt-4 text-center">
        <button type="submit" class="btn btn-success">Add Employee</button>
        <a href="employeeMaster.jsp" class="btn btn-secondary">Cancel</a>
      </div>
    </form>
  </div>


<!-- </div> -->
</main>


<!-- </div> -->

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

    