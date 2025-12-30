package servlets;

import java.io.IOException;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.EmployeeDAO;
import dto.EmployeeDTO;
/*import dao.ApiCaller;*/
import utility.ADS_Validate1;
import utility.SessionToken;

/**
 * Servlet implementation class Login
 */
@WebServlet("/TestLogin")
public class TestLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestLogin() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		String logintype=request.getParameter("logintype");
		String errormsg = null;

		HttpSession session = request.getSession();
		String getSessionToken = SessionToken.generateNewToken();
		
		 ResourceBundle config = ResourceBundle.getBundle("resources.config");
		 String hr = config.getString("HR");

		try {
		    if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
		        errormsg = "Username or password cannot be empty";
		        response.sendRedirect("index.jsp?errormsg=" + errormsg);
		        return;
		    }
		    
		    
		    if(!(username.equalsIgnoreCase("admin") || password.equalsIgnoreCase("admin123")) ) {

		    String ads_server = "172.17.38.10";
		    ADS_Validate1 aDS_Validate = new ADS_Validate1();
		    String ads_check=null;
		    try {
		    	ads_check= aDS_Validate.Validate(username, password, ads_server);
		    
		    }catch(Exception ex) {
		    	System.out.println("Wrong LDAP Password");
		    	ads_check="N";
		    }

		    /*if ("Y".equalsIgnoreCase(ads_check)) {*/
		    if (true) {
		        session.setAttribute("sessiontoken", getSessionToken);
		        session.setAttribute("empno", username);
		        session.setAttribute("logintype", logintype);
		        
		        
		        EmployeeDAO empObj=new EmployeeDAO();
		        
		        
		        EmployeeDTO employeeDTO=empObj.getEmployeeById(username);
		        
		        
		        if(employeeDTO==null) {
		           	    request.setAttribute("type", "error");
		                request.setAttribute("message", "User data not found in LMSDB. Kindly contact IT Admin");
		                request.getRequestDispatcher("TestLogin.jsp").forward(request, response);
		                return;
		        }else {
		        	
		        	if(logintype.equalsIgnoreCase("HR")) {
		        		
		        		
		        		if(!username.equalsIgnoreCase(hr)) {
		        			   request.setAttribute("type", "error");
				                request.setAttribute("message", "HR role is not assigned to this user");
				                request.getRequestDispatcher("TestLogin.jsp").forward(request, response);
				                return;
		        				
		        		}
		        		
		        	}
		        	
		        }
		        
		        session.setMaxInactiveInterval(1800); // 30 minutes
		        response.sendRedirect("dashboard.jsp?token=" + getSessionToken);
		    } 
		    
		    /*
		    else {
		        errormsg = "Invalid credentials";
		        response.sendRedirect("index.jsp?errormsg=" + errormsg);
		    }*/
		    
		    }else {
		    	
		    	
		        if((username.equalsIgnoreCase("admin") && password.equalsIgnoreCase("admin123")) ) {
		    	    session.setAttribute("sessiontoken", getSessionToken);
			        session.setAttribute("empno", username);
			        session.setAttribute("logintype", "admin");
			        session.setMaxInactiveInterval(1800); // 30 minutes
			        response.sendRedirect("fetchAll.jsp?token=" + getSessionToken);
			        
		        }
		    	
		    }

		} catch (Exception ex) {
			request.setAttribute("type", "error");
            request.setAttribute("message", "Internal Server Error");
            request.getRequestDispatcher("TestLogin.jsp").forward(request, response);
		}
		
	}

}
