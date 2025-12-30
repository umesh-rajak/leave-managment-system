package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.EmployeeDAO;
import dto.EmployeeDTO;


@WebServlet("/UpdateEmployee")
public class UpdateEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public UpdateEmployee() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        // Retrieve form parameters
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

		/*
		 * // Logging for debugging System.out.println("Updating Employee: " + empCode);
		 * System.out.println("Name: " + employeeName); System.out.println("Division: "
		 * + division); System.out.println("Designation: " + designation);
		 * System.out.println("Post Name: " + postName);
		 * System.out.println("Mobile No: " + mobileNo); System.out.println("Email: " +
		 * emailAddress); System.out.println("Gender: " + gender);
		 * System.out.println("Manager Code: " + managerEmpCode);
		 * System.out.println("Manager Name: " + managerName);
		 * System.out.println("Manager Email: " + managerEmail);
		 * System.out.println("Manager Mobile: " + managerMobileNo);
		 */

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

        // Save to DB
        EmployeeDAO empDAO = new EmployeeDAO();
        boolean success = empDAO.updateEmployee(empDTO); // or empDAO.update(empDTO)

        // Redirect with message
        if (success) {
        	
        	System.out.println("Employee Update Successful: " + empCode);

        	String message = "Information updated successfully for " + employeeName + " [" + empCode + "]";
        	String token = (String) session.getAttribute("sessiontoken");

        	response.sendRedirect("./employeeMaster.jsp?msg=" + java.net.URLEncoder.encode(message, "UTF-8") + "&token=" + token);
        } else {
            response.sendRedirect("./employeeMaster.jsp?msg=Something went wrong!&token=" + session.getAttribute("sessiontoken"));
        }
    }
}