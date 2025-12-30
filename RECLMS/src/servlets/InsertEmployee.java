package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.EmployeeDAO;
import dto.EmployeeDTO;


/**
 * Servlet implementation class InsertEmployee
 */
@WebServlet("/InsertEmployee")
public class InsertEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InsertEmployee() {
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
		HttpSession session=request.getSession();
		
		String empCode = request.getParameter("empCode");
		String employeeName = request.getParameter("employeeName");
		String division = request.getParameter("division");
		String designation = request.getParameter("designation");
		String postName = request.getParameter("postName");
		String mobileNo = request.getParameter("mobileNo");
		String emailAddress = request.getParameter("emailAddress");
		String gender = request.getParameter("gender");
		String managerEmpCode = request.getParameter("managerEmpCode");
		String managerName = request.getParameter("managerName");
		String managerEmail = request.getParameter("managerEmail");
		String managerMobileNo = request.getParameter("managerMobileNo");
		
		
	    // Populate DTO
        EmployeeDTO empDTO = new EmployeeDTO();
        empDTO.setEmpCode(empCode);
        empDTO.setEmployeeName(employeeName);
        empDTO.setDivision(division);
        empDTO.setDesignation(designation);
        empDTO.setPostName(postName);
        empDTO.setMobileNo(mobileNo);
        empDTO.setEmailAddress(emailAddress);
        empDTO.setGender(gender);
        empDTO.setManagerEmpCode(managerEmpCode);
        empDTO.setManagerName(managerName);
        empDTO.setManagerEmail(managerEmail);
        empDTO.setManagerMobileNo(managerMobileNo);
		
        
        EmployeeDAO empDAO = new EmployeeDAO();
        boolean success = empDAO.insertEmployee(empDTO); 

        
        if (success) {
        	
        	System.out.println("Employee Added Successful: " + empCode);

        	String message = "Information added successfully for " + employeeName + " [" + empCode + "]";
        	String token = (String) session.getAttribute("sessiontoken");

        	response.sendRedirect("./addEmployee.jsp?msg=" + java.net.URLEncoder.encode(message, "UTF-8") + "&token=" + token);
        } else {
            response.sendRedirect("./addEmployee.jsp?msg=Something went wrong!&token=" + session.getAttribute("sessiontoken"));
        }
		
		
		
		
		
		
	}

}
