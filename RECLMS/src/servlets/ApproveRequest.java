package servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Year;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.EmployeeDAO;
import dao.LeaveApplicationDAO;
import dao.LeaveBalanceDAO;
import dto.EmployeeDTO;
import dto.LeaveApplicationDTO;
import dto.LeaveBalanceDTO;
import utility.SendEmail;


/**
 * Servlet implementation class ApproveIDCardRequest
 */
@WebServlet("/ApproveRequest")
public class ApproveRequest extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private String status;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ApproveRequest() {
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

	    HttpSession session = request.getSession();
	    String requestId = request.getParameter("requestId");
	    String action = request.getParameter("action");
	    String remark = request.getParameter("remark");
	    String currentUser = (String) session.getAttribute("empno");
	    String requestType = request.getParameter("request_type");
	    
	    	
	    try {

	    	System.out.println("Request ID: " + requestId);
	    	System.out.println("Action: " + action);
	    	System.out.println("Remark: " + remark);
	    	System.out.println("Current User (empno): " + currentUser);
	    	System.out.println("Request Type: " + requestType);
	    	
	    	
	    	LeaveApplicationDAO leaveApplnDAO=new LeaveApplicationDAO();
	    	
	    	LeaveApplicationDTO leaveDetails=leaveApplnDAO.getLeaveApplicationById(requestId); 
	    	
	    	String empId=leaveDetails.getEmpId();
	    	int leaveTypeId=leaveDetails.getLeaveTypeId();
	        int year = Year.now().getValue();
	        double daysBetween=leaveDetails.getDays();
	        
	        
	        
	    	
	        
	        if(action.equalsIgnoreCase("APPROVE")) {
						        // Check and update leave balance
						        LeaveBalanceDAO leaveBalDAO = new LeaveBalanceDAO();
						        try {
						        	 LeaveBalanceDTO leaveBal=null;
						        	if(leaveTypeId!=5) {
						        		leaveBal = leaveBalDAO.getLeaveBalance(empId, leaveTypeId, year);
						        	}else {
						        		leaveBal = leaveBalDAO.getLeaveBalance(empId, 2, year);
						        		
						        	}
						            if (leaveBal != null && leaveBal.getClosingBalance() >= daysBetween) {
						            	
						            	
						            	
						            	if(leaveTypeId!=5) {
							        	//	leaveBal = leaveBalDAO.getLeaveBalance(empId, leaveTypeId, year);
						            		
						            	    double closingBal = leaveBal.getClosingBalance() - daysBetween;
							                leaveBal.setOpeningBalance(leaveBal.getOpeningBalance());
							                leaveBal.setUsed(leaveBal.getUsed() + daysBetween);
							                leaveBal.setClosingBalance(closingBal);
						            		
							        	}else {
							        		//leaveBal = leaveBalDAO.getLeaveBalance(empId, 2, year);
							        	    double closingBal = leaveBal.getClosingBalance() - daysBetween*2;
							                leaveBal.setOpeningBalance(leaveBal.getOpeningBalance());
							                leaveBal.setUsed(leaveBal.getUsed() + daysBetween*2);
							                leaveBal.setClosingBalance(closingBal);
							        		
							        		
							        	}
						            	
						            
					
						                if (leaveBalDAO.updateLeaveBalance(leaveBal)) {
						                    System.out.println("Leave balance updated.");
						                    
						                    
						                    leaveDetails.setStatus(action);
						    	        	String applicationId=requestId;
						    	        	
						    	           	//CHECK ((`status` in (_utf8mb4'Pending',_utf8mb4'Approved',_utf8mb4'Rejected')))
						    	        	String statusFinal="Approved";
						    	        	
						    	        	int approvedBy=Integer.parseInt(currentUser);
						    	        	Timestamp approvedOn = new Timestamp(System.currentTimeMillis());
						    	        	boolean updateStaus=leaveApplnDAO.updateLeaveApproval(applicationId, statusFinal, approvedBy, approvedOn);
						    	        	if(updateStaus) {
						    	        		
						    	        		
						    	        		EmployeeDAO empObj=new EmployeeDAO();
						    	        		
						    	        		String requestedBy=empId;
						    	        		
						    	        		
						    	        		EmployeeDTO empDTO=empObj.getEmployeeById(requestedBy);
						    	        		
						    	        		
						    	        		
						    	        		
						    	        		if(empDTO!=null) {
						    	        		
						    	        			String email=empDTO.getEmailAddress();
						    	        			
						    	        			if(email!=null) {
														/*
														 * SendEmail.sendEmail(email,"Leave Approved !",
														 * "Hi,\n\nYour Cartridge Request has been approved.\n\nKindly collect it from IT ADMIN department.\n\nRegards,\n\nIT ADMIN"
														 * );
														 */
						    	        				
						    	        				SendEmail.sendEmail(
						    	        					    email,
						    	        					    "Leave Request Approved!",
						    	        					    "Hi,\n\nYour leave request (Request ID: " + requestId + ") has been approved.\n\n" +
						    	        					    "You may now proceed as per the approved schedule.\n\n" +
						    	        					    "Regards,\n\nHR Department"
						    	        					);
						    	        				
						    	        				
						    	        			}
						    	        		}
						    	        		
						    	        		
						    	        		
						    	        		
						    	        		
						    	        		
						    	        		
						    	        		System.out.println("Leave Approved Successfully !!!");
						    	        		request.setAttribute("type", "success");
						                		request.setAttribute("message", "Leave Request with ID #"+requestId+" Approved !!!");
						                        request.getRequestDispatcher("tasklist.jsp").forward(request, response);
						                        return;
						    	        	}
						                    
						                    
						                    
						                    
						                    
						                    
						                    
						                	request.setAttribute("type", "success");
						            		request.setAttribute("message", "Leave Request with ID #"+requestId+" Approved !!!");
						                    request.getRequestDispatcher("tasklist.jsp").forward(request, response);
						                    return;
						                    
						                    
						                } else {
						                    System.out.println("Failed to update leave balance.");
						                    
						                    System.out.println("Update function nai chala bhai");
						                    
						                }
						            } else {
						            	request.setAttribute("type", "warning");
						                request.setAttribute("message", "Insufficient leave balance.");
						                request.getRequestDispatcher("tasklist.jsp").forward(request, response);
						                return;
						            }
						        } catch (SQLException e) {
						            System.out.println("Error accessing leave balance.");
						            
						            
						            System.out.println("Abhi overall kuch problem hain");
						            e.printStackTrace();
						        }
	        
	        
	        }else {
	        	
	        	leaveDetails.setStatus(action);
	        	String applicationId=requestId;
	        	
	        	
	        	
	        	
	        	
	    		EmployeeDAO empObj=new EmployeeDAO();
        		
        		String requestedBy=empId;
        		
        		
        		EmployeeDTO empDTO=empObj.getEmployeeById(requestedBy);
        		
        		
        		
        		
        		if(empDTO!=null) {
        		
        			String email=empDTO.getEmailAddress();
        			
        			if(email!=null) {
						/*
						 * SendEmail.sendEmail(email,"Leave Approved !",
						 * "Hi,\n\nYour Cartridge Request has been approved.\n\nKindly collect it from IT ADMIN department.\n\nRegards,\n\nIT ADMIN"
						 * );
						 */
        				
        				
        				SendEmail.sendEmail(
        					    email,
        					    "Leave Request Rejected",
        					    "Hi,\n\nWe regret to inform you that your leave request (Request ID: " + requestId + ") has been rejected.\n\n" +
        					    "For further details, please contact the HR Department.\n\n" +
        					    "Regards,\n\nHR Department"
        					);
        	
        				
        				
        			}
        		}
	        	

	        	
	        	//CHECK ((`status` in (_utf8mb4'Pending',_utf8mb4'Approved',_utf8mb4'Rejected')))
	        	String statusFinal="Rejected";
	        	int approvedBy=Integer.parseInt(currentUser);
	        	Timestamp approvedOn = new Timestamp(System.currentTimeMillis());
	        	boolean updateStaus=leaveApplnDAO.updateLeaveApproval(applicationId, statusFinal, approvedBy, approvedOn);
	        	if(updateStaus) {
	        		System.out.println("Leave Rejact Staus Updated Successfully !!!");
	        		request.setAttribute("type", "success");
            		request.setAttribute("message", "Leave Request with ID #"+requestId+" Rejected !!!");
                    request.getRequestDispatcher("tasklist.jsp").forward(request, response);
                    return;
	        	}
	        	
	        	
	        	
	        }
	    	

	    	
	    	
	    	
	    	

			/*
			 * request.setAttribute("workflowStatus", action + " Done !!!");
			 * RequestDispatcher dispatcher =
			 * request.getRequestDispatcher("tasklist.jsp?token=" +
			 * session.getAttribute("sessiontoken")); dispatcher.forward(request, response);
			 */

	    } catch (Exception e) {
	        System.out.println("Error processing ID card approval");
	        System.out.println("Completely failed !!!");
	        e.printStackTrace();
	        request.setAttribute("type", "error");
    		request.setAttribute("message", "Internal Server Error !");
            request.getRequestDispatcher("tasklist.jsp").forward(request, response);
            return;
	    }
	}

}
