package servlets;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.LeaveBalanceDAO;
import dto.LeaveBalanceDTO;

/**
 * Servlet implementation class LeaveCredit
 */
@WebServlet("/LeaveCredit")
public class LeaveCredit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LeaveCredit() {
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
		
		String emp_id=request.getParameter("emp_id");
		String year=request.getParameter("year");
		int yearInt=Integer.parseInt(year);
		String opening_balance=request.getParameter("opening_balance");
		String used=request.getParameter("used");
		String leave_type_id=request.getParameter("leave_type_id");
		int leaveTypeIdInt=Integer.parseInt(leave_type_id);
	
		double openingBalanceDbl = Double.parseDouble(opening_balance);
		double usedDbl = Double.parseDouble(used);
		double closingBalDbl = openingBalanceDbl-usedDbl;
		

		System.out.println("Employee ID: " + emp_id);
		System.out.println("Year: " + year);
		System.out.println("Opening Balance: " + opening_balance);
		System.out.println("Used: " + used);

		LeaveBalanceDTO leaveBalanceDTO=new LeaveBalanceDTO();
		
		leaveBalanceDTO.setEmpId(emp_id);
		leaveBalanceDTO.setYear(yearInt);
		leaveBalanceDTO.setLeaveTypeId(leaveTypeIdInt);
		leaveBalanceDTO.setOpeningBalance(openingBalanceDbl);
		leaveBalanceDTO.setClosingBalance(closingBalDbl);
		
		
		
		
		
		
		LeaveBalanceDAO leaveBalanceDAO=new LeaveBalanceDAO();
		
		String message=null;
		if(leaveBalanceDAO.insertOrUpdateLeaveBalance(leaveBalanceDTO)) {
			message="Leave Credit Given to Employee with EmpID:#"+emp_id;
			request.setAttribute("type", "success");
			request.setAttribute("message", message);
			request.getRequestDispatcher("giveLeaveCredit.jsp").forward(request, response);
			
			
		}else {
			message="Something went wrong while giving leave credit to Employee #"+emp_id;
			request.setAttribute("type", "error");
			request.setAttribute("message", message);
			request.getRequestDispatcher("giveLeaveCredit.jsp").forward(request, response);
			
			
		}
		
		
		
		
		
	}

}
