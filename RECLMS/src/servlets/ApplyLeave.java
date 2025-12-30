package servlets;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.Year;
import java.time.temporal.ChronoUnit;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import connection.ConnectionManager;
import dao.*;
import dto.*;

@WebServlet("/ApplyLeave")
public class ApplyLeave extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ApplyLeave() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String empCode = (String) session.getAttribute("empno");

        // Request parameters
        String empId = request.getParameter("emp_id");
        String empName = request.getParameter("emp_name");
        int leaveTypeId = Integer.parseInt(request.getParameter("leave_type"));
        String location = request.getParameter("location");
        String dtFromStr = request.getParameter("dt_from");
        String dtToStr = request.getParameter("dt_to");
        String leaveDuration = request.getParameter("leave_duration");
        String halfDay = request.getParameter("half_day");
        String purpose = request.getParameter("purpose");
		/* String approverId = request.getParameter("approve_by"); */
        String remarks = request.getParameter("remarks");

        int year = Year.now().getValue();
        double daysBetween = 0;

        // Calculate leave days
        LocalDate fromDate = LocalDate.parse(dtFromStr);
        LocalDate toDate = LocalDate.parse(dtToStr);
        
        
        
        
        


		/*
		 * 1 Earned Leave 2 Half Pay Leave 3 Casual Leave 4 Restricted Holiday 5
		 * Commuted Leave
		 */
        switch(leaveTypeId) {
        
        case 1:
        	
        	//case for EL
        	
        	daysBetween = ChronoUnit.DAYS.between(fromDate, toDate) + 1;
        	
        	
        	break;
        case 2:
        	//case for HPL
        	
        	daysBetween = ChronoUnit.DAYS.between(fromDate, toDate) + 1;
        	
        	break;
        case 3:
        	//case for CL
        	
        	daysBetween = ChronoUnit.DAYS.between(fromDate, toDate) + 1;
        	int saturdaySundayCount=SaturdaySundayDAO.countWeekends(fromDate, toDate);
        	int holidayCount=0;
        	try {
        		holidayCount=CountHolidayDAO.countWeekdayHolidaysFromDB(fromDate, toDate);
			} catch (SQLException e) {
				System.out.println("Error in fetching holiday count");
				e.printStackTrace();
			}
        	
        	

            if ("Full".equalsIgnoreCase(leaveDuration)) {
                daysBetween = ChronoUnit.DAYS.between(fromDate, toDate) + 1 -(saturdaySundayCount+holidayCount);
            }else if ("Half".equalsIgnoreCase(leaveDuration)) {
            	
            	
            	if(fromDate!=toDate) {
                
            		request.setAttribute("type", "warning");
            		request.setAttribute("message", "Half-day CL leave cannot be applied for a date range. Start and end dates must be the same.");
                    request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
                    return;
            
            	}else {
            		daysBetween = 0.5;	
            		
            	}
            }
        	
        	
        	break;
        case 4:
        	//case for RH
        	
        	

        	int rhHolidayCount=0;
        	try {
        		rhHolidayCount=CountHolidayDAO.countWeekdayHolidaysFromRHDB(fromDate, toDate);
			} catch (SQLException e) {
				System.out.println("Error in fetching holiday count");
				e.printStackTrace();
			}
        	
        	
        	
        	
        	if(rhHolidayCount!=0) {
        		daysBetween = ChronoUnit.DAYS.between(fromDate, toDate) + 1;
        	}else {
        		 request.setAttribute("type", "warning");
                 request.setAttribute("message", "No RH falls under this range!");
                 request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
                 return;
        	}
        	
        	
        	
        	
        	
        	
        	
        	
        	
        	break;
        case 5:
        	//case for Commuted Leave
        	daysBetween = ChronoUnit.DAYS.between(fromDate, toDate) + 1;
        	
        	
        	
        	
        	
        	break;
        default:
        }
        
        
        

        boolean isHalfDay = !"Full".equalsIgnoreCase(leaveDuration);
        
        
        
        LeaveBalanceDAO leaveBalDAO = new LeaveBalanceDAO();
        try {
        	LeaveBalanceDTO leaveBal=null;
        	if(leaveTypeId==5) {
        		leaveBal= leaveBalDAO.getLeaveBalance(empId, 2, year);
        	}else {
        		leaveBal = leaveBalDAO.getLeaveBalance(empId, leaveTypeId, year);
        	}
            if (leaveBal != null && leaveBal.getClosingBalance() >= daysBetween) {
            	
            
            }else {
            	
            	  request.setAttribute("type", "warning");
                  request.setAttribute("message", "Insufficient Leave Balance!");
                  request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
                  return;
            	
            	
            }
        }catch(Exception e) {
        	System.out.println("Error in calling leave balance dao");
        	e.printStackTrace();
        	
        	
        }
        
        

        // Generate application ID
        String newKey = null;
        try (Connection conn = ConnectionManager.getLeaveConnection()) {
            CallableStatement stmt = conn.prepareCall("{CALL keygenrate(?, ?, ?)}");
            stmt.setString(1, empId);
            stmt.setInt(2, leaveTypeId);
            stmt.registerOutParameter(3, Types.VARCHAR);
            stmt.execute();
            newKey = stmt.getString(3);
        } catch (SQLException e) {
            System.out.println("Error generating application ID");
            e.printStackTrace();
        }

        // Prepare DTO
        LeaveApplicationDTO leaveDto = new LeaveApplicationDTO();
        leaveDto.setApplicationId(newKey);
        leaveDto.setEmpId(empId);
        leaveDto.setLeaveTypeId(leaveTypeId);
        leaveDto.setDtFrom(Date.valueOf(fromDate));
        leaveDto.setDtTo(Date.valueOf(toDate));
        leaveDto.setDays(daysBetween);
        leaveDto.setPurpose(purpose);
        leaveDto.setStatus("Pending");
        leaveDto.setAppliedOn(new Timestamp(System.currentTimeMillis()));
        
        
        leaveDto.setApprovedBy(0);
        leaveDto.setRemarks(remarks);
        leaveDto.setHalfDay("First".equals(halfDay) || "Second".equals(halfDay) ? halfDay : null);
        leaveDto.setisHalfDay(isHalfDay);

        // Fetch manager info
        EmployeeDAO empDAO = new EmployeeDAO();
        try {
            EmployeeDTO empData = empDAO.getEmployeeById(empCode);
            leaveDto.setSentTo(empData.getManagerEmpCode());
        } catch (SQLException e) {
            System.out.println("Error fetching employee info");
            e.printStackTrace();
        }

  

        // Save leave application
        LeaveApplicationDAO leaveDAO = new LeaveApplicationDAO();
        try {
            boolean saved = leaveDAO.insertLeaveApplication(leaveDto);
            if (saved) {
                LeaveAuditDTO audit = new LeaveAuditDTO();
                audit.setApplicationId(newKey);
                audit.setAction("APPLIED");
                audit.setDetails("Applied By Applicant");
                audit.setTimestamp(new Timestamp(System.currentTimeMillis()));
                audit.setPerformedBy(Integer.parseInt(empCode));
                audit.setEmpId(Integer.parseInt(empCode));

                LeaveAuditDAO auditDAO = new LeaveAuditDAO();
                auditDAO.insertAudit(audit);

                request.setAttribute("type", "success");
                request.setAttribute("message", "Entry ID #" + newKey + " saved successfully!");
                request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
            } else {
                System.out.println("Failed to save leave application.");
                
                request.setAttribute("type", "error");
                request.setAttribute("message", "Something went Wrong while saving Leave Data");
                request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
                
                
            }
        } catch (SQLException e) {
            System.out.println("Error saving leave application.");
            
            request.setAttribute("type", "error");
            request.setAttribute("message", "Internal Server Error");
            request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
            
            e.printStackTrace();
        }
    }

    
    
    
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }
}