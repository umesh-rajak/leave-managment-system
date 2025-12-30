
       <%if(session != null)
        {
            session.invalidate();
           // response.sendRedirect("http://172.17.38.60/sso/logout.php");
           
            response.sendRedirect("TestLogin.jsp");
        }
       
       
       %>





<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>REC Dashboard</title>
<style>

.alkatra-mainhead {
  font-family: "Alkatra", system-ui;
  font-optical-sizing: auto;
  font-weight: 400;
  font-style: normal;
}
</style>

</head>
<body >
<div class="page-wrapper">
<jsp:include page="./static/head.jsp"></jsp:include>
<main class="content">
		<div class="header-section">
          	<nav class="navbar navbar-expand-lg navbar-light bg-light" id="custm-nav">
				  <div class="container-fluid d-flex justify-content-center">
				    <h4 class="mb-0 text-center">Common Requests Portal</h4>
				    
				  </div>
				</nav>
            
        </div>

 <div class="login-container mx-auto">
  

				<%
				    String errormsg = request.getParameter("errormsg");
				    if (errormsg != null && !errormsg.trim().isEmpty()) {
				%>
				<script>
				swal("<%= errormsg.replace("'", "\\'") %>", "Wrong username or password", "warning").then(() => {
					const url = new URL(window.location.href);
					url.searchParams.delete('errormsg');
					window.history.replaceState({}, document.title, url.toString());
					location.reload();
				});
				
				</script>
				<%
				    }
				%>
   
		    <form action="Login" method="post">
		  	<nav class="navbar navbar-light ">
				  <div class="container d-flex justify-content-center">
				    <a class="navbar-brand  p-2" href="#">
				      <img src="img/reclogo.png" class="img-fluid border border-warning p-1" style="max-height: 60px;" alt="Logo">
				    </a>
				  </div>
			</nav>
		      <h3 class="text-center mb-4">Employee Login</h3>
		      <div class="mb-3">
		        <label for="username" class="form-label">Username</label>
		        <input type="text" class="form-control" id="username" name="username" required>
		      </div>
		      <div class="mb-3">
		        <label for="password" class="form-label">Password</label>
		        <input type="password" class="form-control" id="password" name="password" required>
		      </div>
		      <button type="submit" class="btn btn-primary w-100">Login</button>
		    </form>
	  </div>
	</main>
<jsp:include page="./static/foot.jsp"></jsp:include>
</div>
</body>
</html> --%>