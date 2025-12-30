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
  
  if (message != null ) {
  %>
<script>
  swal({
      title: "Success!",
      text: "<%= message %>",
      icon: "success"
  }).then(function() {
      window.location.href = "<%= request.getRequestURI() %>";
  });
</script>
<%
  }
%>
    
      <h1 class="text-center momo-trust-display-regular">Leave Credit Triggers</h1>
      
      
      <div class="text-center">
        <h2>Trigger Leave Credit Jobs</h2>
        
	   	<form action="JobTriggerServlet" method="post">
	        <button class="btn btn-success" name="jobType" value="el">Run EL Credit Job</button>
	        <button class="btn btn-secondary" name="jobType" value="cl">Run CL Credit Job</button>
	        <button class="btn btn-primary" name="jobType" value="hpl">Run HPL Credit Job</button>
	        <button class="btn btn-danger" name="jobType" value="rh">Run RH Credit Job</button>
	    </form>
    
    	</div>
      
     
    </div>
  </div>
  
  
  </div>

  <jsp:include page="./static/foot.jsp"></jsp:include>


</body>
</html>