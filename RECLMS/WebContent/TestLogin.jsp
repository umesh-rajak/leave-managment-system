<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Admin Connect</title>
  <link rel="shortcut icon" href="img/reclogo.png">
  <!-- <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"> -->
  <!-- <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script> -->
  <style>
/* body {
      background: linear-gradient(to right, #e0f7fa, #ffffff);
      font-family: 'Segoe UI', sans-serif;
    }  */
 .login-container {
      max-width: 500px!important;
      background-color: #fff;
      padding: 30px;
      border-radius: 10px;
      box-shadow: 0 0 20px rgba(0,0,0,0.1);
      width:100%!important;
      margin-top: 10%!important;
    } 
    .navbar-brand img {
      max-height: 50px;
    }
    .header-section {
      background-color: #f8f9fa;
      padding: 15px 0;
      box-shadow: 0 2px 4px rgba(0,0,0,0.05);
    }
    .btn-primary {
      background-color: #007bff;
      border: none;
    }
    .btn-primary:hover {
      background-color: #0056b3;
    }
    
    
.zoomed-background {
      background-image: url('./img/design/bg_sai.jpg');
      background-repeat: no-repeat;
      background-size: 100%;
      background-position: center;
      image-rendering: auto;
    }
    
    .separatorDiv span {
    background: #fff;
    padding: 8px 20px;
    display: inline-block;
    border-radius: 20px;
    position: relative;
    line-height: 17px;
    text-transform: capitalize;
    font-weight: 700;
    color: #fe7d1f;
}
    
    
  </style>
</head>
<body class="zoomed-background">



  <jsp:include page="./static/head.jsp"></jsp:include>

  <main class="content">
  <div class="page-wrapper">
 <!--    <div class="header-section text-center">
      <h4 class="mb-0">Attendance Management Portal</h4>
 
      
      
    </div> -->


     <!-- <h1 class="text-center momo-trust-display-regular m-5">REC Leave Management System</h1> -->
     
   

    <div class="container d-flex justify-content-center ">
      <div class="login-container card p-5 ">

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

			<h3 class="mt-3 momo-trust-display-regular text-center">REC Leave Management System</h3>
  			
        <form action="TestLogin" method="post">
          <div class="text-center mb-4">
            <a class="navbar-brand" href="#">
              <img src="img/reclogo.png" alt="REC Logo" class="img-fluid  p-1">
            </a>
            <div class="separatorDiv m-5 text-center">
             <span style="font-size:18px;">User Login</span>
    		</div>
          </div>
          <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <input type="text" class="form-control" id="username" name="username" required>
          </div>
          <div class="mb-3">
            <label for="password" class="form-label">Password</label>
            <input type="password" class="form-control" id="password" name="password" required>
          </div>
          <div class="mb-3">
            <label for="logintype" class="form-label">Login Type</label>
			<select class="form-control" id="logintype" name="logintype" required>
			    <option value="">Select Login Type</option>
			    <option value="Employee">Employee</option>
			    <option value="HR">HR</option>
			  </select>
            
          </div>
          <button type="submit" class="btn btn-primary w-100">Login</button>
        </form>

      </div>
    </div>
</div>


  </main>

  <jsp:include page="./static/foot.jsp"></jsp:include>

</body>
</html>
