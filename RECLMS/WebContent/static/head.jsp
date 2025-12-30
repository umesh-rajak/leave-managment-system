<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <meta http-equiv="X-UA-Compatible" content="IE=EDGE">
    <link rel="shortcut icon" href="img/reclogo.png">
    <title>Admin Connect</title>

    <!-- Bootstrap & UI Libraries -->
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <link rel="stylesheet" href="css/bootstrap.css">
    <link rel="stylesheet" href="css/jquery-ui.css">
    <link rel="stylesheet" href="css/ui.daterangepicker.css">
    <link rel="stylesheet" href="css/datatable/dataTables.bootstrap.min.css">
    <link rel="stylesheet" href="css/datapicker/datepicker3.css">
    <link rel="stylesheet" href="css/datapicker/datestyle.css">

    <!-- Custom Styles -->
    <link rel="stylesheet" href="css/style.css">
    <link rel="stylesheet" href="css/style1.css">
    <link rel="stylesheet" href="css/font-awesome.min.css">

    <!-- Side Menu -->
    <link rel="stylesheet" href="newsidemenu/css/style.css">
    <link rel="stylesheet" href="newsidemenu/css/font-awesome.min.css">
    <link href="newsidemenu/css/fonts.css" rel="stylesheet">
    
    
<!--     <link rel="preconnect" href="https://fonts.googleapis.com">
	<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
	<link href="https://fonts.googleapis.com/css2?family=Alkatra:wght@400..700&display=swap" rel="stylesheet"> -->
    

    <!-- Fonts -->
   <!--  <link href="https://fonts.googleapis.com/css?family=Open+Sans:300,400,600,700|Nunito:300,400,600,700|Poppins:300,400,500,600,700" rel="stylesheet"> -->

    <!-- Scripts -->
    <script src="js/data-table/jquery-1.12.4.js"></script>
    <script src="js/data-table/jquery-1.12.4.js"></script>
    <script src="js/bootstrap.min.js"></script>
    <script src="js/pdfmake.min.js"></script>
    <script src="js/vfs_fonts.js"></script>
    <script src="excelstyle/datatables.min.js"></script>
    <script src="newsidemenu/fonts/a076d05399.js" crossorigin="anonymous"></script>
    <script src="js/sweetalert.min.js" ></script>
    
    <link rel="stylesheet" href="css/style.css">
    
    <link rel="preconnect" href="https://fonts.googleapis.com">
	<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
	<link href="https://fonts.googleapis.com/css2?family=Momo+Trust+Display&display=swap" rel="stylesheet">
	<style>
	
	.momo-trust-display-regular {
	  font-family: "Momo Trust Display", sans-serif;
	  font-weight: 400;
	  font-style: normal;
	  
	  color: #005aab;
	  
	  margin-bottom:2%;
	}
    
    
	.custom-height {
	    height: 90vh;
	}
    
    


<!-- <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css"> -->

    
<!--     <link href= 
'https://ajax.googleapis.com/ajax/libs/jqueryui/1.12.1/themes/ui-lightness/jquery-ui.css' 
          rel='stylesheet'> 
    
    <script src= 
"https://ajax.googleapis.com/ajax/libs/jquery/3.1.1/jquery.min.js" > 
    </script> 
    
    <script src= 
"https://ajax.googleapis.com/ajax/libs/jqueryui/1.12.1/jquery-ui.min.js" >  -->
    </script> 
    
    

    <!-- Custom Styles -->
    <style>
    
    /*	
  
        html, body {
            height: 100%;
            margin: 0;
        }

        .footer-inner {
            background-image: linear-gradient(to right, #1f60b0, #1f60b0);
            color: #fff;
            font-weight: 500;
        }

        #custmDropdown, #custmDropdown1, #custmDropdown2 {
            background-image: linear-gradient(to right, #faa61a, #faa61a);
        }

        #custm-nav {
            background-image: linear-gradient(to right, #1f60b0, #1f60b0);
        }

        #custm-nav ul li a:hover {
            color: #fff;
            background-color: #cc0113 !important;
            font-weight: 500;
            font-size: 15px;
        }

        .custm-bread1 {
            background: linear-gradient(#b32f3b, #b32f3b);
            color: #fff;
        }

        .custm-bread2 {
            background: linear-gradient(#f7f7f7, #f7f7f7);
            color: #fff;
        }

        #scroll {
            position: fixed;
            right: 10px;
            bottom: 50px;
            width: 45px;
            height: 45px;
            background-color: #09c;
            text-indent: -9999px;
            border-radius: 60px;
        }

        #scroll span {
            position: absolute;
            top: 50%;
            left: 50%;
            margin-left: -8px;
            margin-top: -12px;
            border: 8px solid transparent;
            border-bottom-color: #ffffff;
        }

        .scrollTop {
            position: fixed;
            right: 10px;
            bottom: 50px;
            opacity: 0;
            transition: all 0.4s ease-in-out;
        }

        .scrollTop a {
            font-size: 18px;
            color: #fff;
        }

        .nav-link {
            width: auto !important;
            padding: 5px 10px !important;
        }

        .user-area .user-menu .nav-link {
            color: #607d8b;
            display: block;
            font-size: 13px;
            line-height: 22px;
            padding: 5px 0 !important;
        }

        .user-area .user-menu {
            background: #fff;
            border: none;
            left: -230% !important;
            right: 0;
            top: 54px !important;
            max-width: 200px;
            padding: 5px 10px;
            position: absolute;
            z-index: 999;
            box-shadow: 0 3px 12px rgba(0, 0, 0, 0.05);
        }

        #date1, #date2, #date3, #date4 {
            background-image: url(img/cal.png);
            background-repeat: no-repeat;
            background-position: center right;
            background-color: white;
        }

        .marginmod {
            margin-left: 10%;
        }

        #dataTable {
            width: 50%;
        }

        .btn-default {
            color: #fff;
            background-color: #6c757d;
            border-color: #6c757d;
        }

        @media only screen and (max-width: 600px) {
            #dataTable {
                width: 100%;
            }
        }

        @media (min-width: 1200px) {
            .container {
                max-width: 100%;
            }
        }
        
        body {
      background-color: #f8f9fa;
    }
    .login-container {
      max-width: 400px;
      margin: 100px auto;
      padding: 30px;
      background-color: #ffffff;
      border-radius: 10px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
      
    }




	html, body {
	  height: 100%;
	  margin: 0;
	}

	.page-wrapper {
	  display: flex;
	  flex-direction: column;
	  min-height: 100vh;
	}

	.content {
	  flex: 1;
	}
	
	
	    .center-icon {
      display: flex;
      justify-content: center;
      align-items: center;
    }

    .edit-icon {
      width: 20px;
      height: 20px;
      cursor: pointer;
    }

    html, body {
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
    
    th{
    background:#1f60b0!important;
    color:white!important;
    }

    .btn-sm {
      font-size: 14px;
      padding: 5px 10px;
      border-radius: 6px;
    }
    
    .list-group-item{
    
    height:90px!important;
    font-size:18px!important;
    	padding-top:10px!important;
    	
    	color:black!important;
  		background:white; 
    
    }
    
    .list-group-item a{
    	padding-top:10px!important;
    }
    
      .list-group-item:hover{

    	background:#1f60b0;
    	color:white!important;
    
    }
    
    .love:hover{
    		background:red;
    	color:white!important;
    	
    }
    */
    
        .edit-icon {
      width: 20px;
      height: 20px;
      cursor: pointer;
    }
    
     :root {
            --primary-color: #4a90e2;
            --bg-color: #f4f7fa;
            --text-color: #333;
            --sidebar-bg: #ffffff;
            --sidebar-hover: #e6f0ff;
        }
        body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 0;
            background-color: var(--bg-color);
            color: var(--text-color);
        }
        .sidebar {
            height: 100%;
            width: 250px;
            position: fixed;
            z-index: 1;
            top: 0;
            left: 0;
            background-color: var(--sidebar-bg);
            overflow-x: hidden;
            transition: 0.3s;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
            white-space: nowrap;
        }
        .sidebar-header {
            padding: 20px;
            display: flex;
            align-items: center;
            justify-content: space-between;
            border-bottom: 1px solid #e0e0e0;
        }
        .sidebar-header h3 {
            margin: 0;
            font-size: 1.2em;
            color: var(--primary-color);
        }
        .toggle-btn {
            background: none;
            border: none;
            color: var(--text-color);
            font-size: 20px;
            cursor: pointer;
            transition: 0.2s;
        }
        .toggle-btn:hover {
            color: var(--primary-color);
        }
        .sidebar a {
            padding: 15px 25px;
            text-decoration: none;
            font-size: 16px;
            color: var(--text-color);
            display: flex;
            align-items: center;
            transition: 0.2s;
        }
        .sidebar a:hover {
            background-color: var(--sidebar-hover);
            color: var(--primary-color);
        }
        .sidebar a i {
            min-width: 30px;
            font-size: 20px;
        }
        #main {
            transition: margin-left .3s;
            padding: 20px;
            margin-left: 250px;
        }
        .sidebar.closed {
            width: 70px;
        }
        .sidebar.closed .sidebar-header h3 {
            display: none;
        }
        .sidebar.closed a span {
            display: none;
        }
        .sidebar.closed ~ #main {
            margin-left: 70px;
        }
        @media screen and (max-width: 768px) {
            .sidebar {
                width: 70px;
            }
            .sidebar .sidebar-header h3 {
                display: none;
            }
            .sidebar a span {
                display: none;
            }
            #main {
                margin-left: 70px;
            }
            .sidebar.open {
                width: 250px;
            }
            .sidebar.open .sidebar-header h3 {
                display: block;
            }
            .sidebar.open a span {
                display: inline;
            }
            .sidebar.open ~ #main {
                margin-left: 250px;
            }
        }
    
    
    
	
</style>

    
</head>