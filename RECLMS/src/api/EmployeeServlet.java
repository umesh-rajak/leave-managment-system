package api;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import com.google.gson.Gson;

import dao.EmployeeDAO;
import dto.EmployeeDTO;
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
	



    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private EmployeeDAO employeeDAO = new EmployeeDAO(); // or use a service layer

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	

		/*
		 * response.setHeader("Access-Control-Allow-Origin", "*"); // or restrict to
		 * specific origin response.setHeader("Access-Control-Allow-Methods",
		 * "GET, POST, OPTIONS"); response.setHeader("Access-Control-Allow-Headers",
		 * "Content-Type");
		 */
   	    
   	    
   	    
   	    
   	    

        String empCode = request.getParameter("empCode");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        HttpSession session=request.getSession();
        
        String token=(String)session.getAttribute("sessiontoken");
        String sessionEmpCode=(String)session.getAttribute("empno");
        
        System.out.println(token);
        
        System.out.println("Parameter :"+empCode +" Session: "+sessionEmpCode);
        
        if(!empCode.equalsIgnoreCase(sessionEmpCode)) {
        	
         	System.out.println("Validation failed ");
        	response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			/* response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); */
               response.getWriter().write("{\"error\":\"Unautherise Access\"}");
               return;
               
        }
        

        try {
            EmployeeDTO employee = employeeDAO.getEmployeeById(empCode);
            if (employee != null) {
                String json = new Gson().toJson(employee);
                out.print(json);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\":\"Employee not found\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
