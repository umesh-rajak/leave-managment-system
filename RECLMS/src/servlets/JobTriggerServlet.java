package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.LeaveBalanceDAO;

/**
 * Servlet implementation class JobTriggerServlet
 */
@WebServlet("/JobTriggerServlet")
public class JobTriggerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public JobTriggerServlet() {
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
		// TODO Auto-generated method stub
		//doGet(request, response);

		 String jobType = request.getParameter("jobType");
		        String message;
		        
		        
				/* LeaveBalanceDAO leaveBalanceDAO=new LeaveBalanceDAO(); */

		        switch (jobType) {
		            case "el":
		            	
		            	
		            	LeaveBalanceDAO.callELCredit();
		                message = "EL Credit Job Triggered Successfully.";
		                break;
		            case "cl":
		            	LeaveBalanceDAO.callCLCredit();
		                message = "CL Credit Job Triggered Successfully.";
		                break;
		            case "hpl":
		            	LeaveBalanceDAO.callHPLCredit();
		                message = "HPL Credit Job Triggered Successfully.";
		                break;
		            case "rh":
		            	LeaveBalanceDAO.callRHCredit();
		                message = "RH Credit Job Triggered Successfully.";
		                break;
		            default:
		                message = "Invalid Job Type.";
		        }

		        request.setAttribute("type", "success");
	            request.setAttribute("message", message);
	            request.getRequestDispatcher("MannualLeaveCredit.jsp").forward(request, response);

		
		
	}

}
