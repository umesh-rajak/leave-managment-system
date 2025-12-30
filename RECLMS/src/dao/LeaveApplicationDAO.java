package dao;

/*
public class LeaveApplicationDAO {

}*/
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.LeaveApplicationDTO;

public class LeaveApplicationDAO {

    public boolean insertLeaveApplication(LeaveApplicationDTO dto) throws SQLException {
        String sql = "INSERT INTO leave_applications (application_id, empCode, leave_type_id, dt_from, dt_to, days, purpose, status, applied_on, approved_by, remarks, half_day,isHalfDay,sent_to) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, ?, ?, ?,?,?)";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, dto.getApplicationId());
            stmt.setString(2, dto.getEmpId());
            stmt.setInt(3, dto.getLeaveTypeId());
            stmt.setDate(4, dto.getDtFrom());
            stmt.setDate(5, dto.getDtTo());
            stmt.setDouble(6, dto.getDays());
            stmt.setString(7, dto.getPurpose());
            stmt.setString(8, dto.getStatus());
            stmt.setInt(9, dto.getApprovedBy());
            stmt.setString(10, dto.getRemarks());
            stmt.setString(11, dto.getHalfDay());
            stmt.setBoolean(12, dto.isHalfDay());
            stmt.setString(13, dto.getSentTo());

            return stmt.executeUpdate() > 0;
        }
    }
    
    
    /*
    public boolean isDateRangeAlreadyApplied(String empId, LocalDate newStart, LocalDate newEnd) throws SQLException {
        String query = "SELECT * FROM leaves WHERE employee_id = ? AND " +
                       "((start_date <= ? AND end_date >= ?) OR " +
                       "(start_date <= ? AND end_date >= ?) OR " +
                       "(? <= start_date AND ? >= end_date))";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, empId);
            ps.setDate(2, Date.valueOf(newStart));
            ps.setDate(3, Date.valueOf(newStart));
            ps.setDate(4, Date.valueOf(newEnd));
            ps.setDate(5, Date.valueOf(newEnd));
            ps.setDate(6, Date.valueOf(newStart));
            ps.setDate(7, Date.valueOf(newEnd));

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true if overlapping leave exists
        }
    }
*/
    
	/*
	 * public boolean isLeaveAlreadyApplied(String empCode, LocalDate fromDate,
	 * LocalDate toDate) throws SQLException { String query =
	 * "SELECT * FROM leave_applications WHERE empCode = ? AND " +
	 * "(dt_from <= ? AND dt_to >= ?)";
	 * 
	 * try ( Connection conn = ConnectionManager.getLeaveConnection();
	 * PreparedStatement ps = conn.prepareStatement(query)) { ps.setString(1,
	 * empCode); ps.setDate(2, Date.valueOf(toDate)); // end of new range
	 * ps.setDate(3, Date.valueOf(fromDate)); // start of new range
	 * 
	 * ResultSet rs = ps.executeQuery(); return rs.next(); // true if overlapping
	 * leave exists } }
	 */
    
    
    /*
    public String getOverlappingLeaveType(String empCode, LocalDate fromDate, LocalDate toDate) throws SQLException {
        String query = "SELECT leave_type_id FROM leave_applications WHERE empCode = ? AND " +
                       "(dt_from <= ? AND dt_to >= ?)";

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
        		
        		
            PreparedStatement ps = conn.prepareStatement(query)
        ) {
        	
        	System.out.println(query);
        	
        	System.out.println(toDate);
        	
        	System.out.println(fromDate);
        
            ps.setString(1, empCode);
            ps.setDate(2, Date.valueOf(toDate));   // end of new range
            ps.setDate(3, Date.valueOf(fromDate)); // start of new range

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("leave_type_id"); // return the leave type ID
            } else {
                return null; // no overlapping leave found
            }
        }
    }*/
    
    public List<String> getOverlappingLeaveTypes(String empCode, LocalDate fromDate, LocalDate toDate) throws SQLException {
        String query = "SELECT leave_type_id FROM leave_applications WHERE empCode = ? AND " +
                       "(dt_from <= ? AND dt_to >= ?)";

        List<String> leaveTypes = new ArrayList<>();

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
            PreparedStatement ps = conn.prepareStatement(query)
        ) {
            System.out.println("Executing query: " + query);
            System.out.println("To Date: " + toDate);
            System.out.println("From Date: " + fromDate);

            ps.setString(1, empCode);
            ps.setDate(2, Date.valueOf(toDate));   // end of new range
            ps.setDate(3, Date.valueOf(fromDate)); // start of new range

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                leaveTypes.add(rs.getString("leave_type_id"));
            }
        }

        return leaveTypes;
    }

    
    
    

    public LeaveApplicationDTO getLeaveApplicationById(String applicationId) throws SQLException {
        String sql = "SELECT * FROM leave_applications WHERE application_id = ?";
        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, applicationId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                LeaveApplicationDTO dto = new LeaveApplicationDTO();
                dto.setApplicationId(rs.getString("application_id"));
                dto.setEmpId(rs.getString("empCode"));
                dto.setLeaveTypeId(rs.getInt("leave_type_id"));
                dto.setDtFrom(rs.getDate("dt_from"));
                dto.setDtTo(rs.getDate("dt_to"));
                dto.setDays(rs.getDouble("days"));
                dto.setPurpose(rs.getString("purpose"));
                dto.setStatus(rs.getString("status"));
                dto.setAppliedOn(rs.getTimestamp("applied_on"));
                dto.setApprovedOn(rs.getTimestamp("approved_on"));
                dto.setApprovedBy(rs.getInt("approved_by"));
                dto.setRemarks(rs.getString("remarks"));
                dto.setHalfDay(rs.getString("half_day"));
                dto.setisHalfDay(rs.getBoolean("isHalfDay"));
                dto.setSentTo(rs.getString("sent_to"));
                return dto;
            }
        }
        return null;
    }
    
    
    public boolean updateLeaveApplication(LeaveApplicationDTO dto) throws SQLException {
        String sql = "UPDATE leave_applications SET empCode = ?, leave_type_id = ?, dt_from = ?, dt_to = ?, days = ?, " +
                     "purpose = ?, status = ?, applied_on = ?, approved_on = ?, approved_by = ?, remarks = ?, " +
                     "half_day = ?, isHalfDay = ?, sent_to = ? WHERE application_id = ?";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, dto.getEmpId());
            stmt.setInt(2, dto.getLeaveTypeId());
            stmt.setDate(3, dto.getDtFrom());
            stmt.setDate(4, dto.getDtTo());
            stmt.setDouble(5, dto.getDays());
            stmt.setString(6, dto.getPurpose());
            stmt.setString(7, dto.getStatus());
            stmt.setTimestamp(8, dto.getAppliedOn());
            stmt.setTimestamp(9, dto.getApprovedOn());
            stmt.setInt(10, dto.getApprovedBy());
            stmt.setString(11, dto.getRemarks());
            stmt.setString(12, dto.getHalfDay());
            stmt.setBoolean(13, dto.isHalfDay());
            stmt.setString(14, dto.getSentTo());
            stmt.setString(15, dto.getApplicationId());

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }
    
    /*
    public boolean updateLeaveApproval(String applicationId, String status, int approvedBy, Timestamp approvedOn) throws SQLException {
        String sql = "UPDATE lms.leave_applications SET status = ?, approved_by = ?, approved_on = ? WHERE application_id = ?";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, approvedBy);
            stmt.setTimestamp(3, approvedOn);
            stmt.setString(4, applicationId);

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }
    */
    
    public boolean updateLeaveApproval(String applicationId, String status, Integer approvedBy, Timestamp approvedOn) throws SQLException {
        String sql = "UPDATE leave_applications SET status = ?, approved_by = ?, approved_on = ? WHERE application_id = ?";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

        	//  CONSTRAINT `leave_applications_chk_2` CHECK ((`status` in (_utf8mb4'Pending',_utf8mb4'Approved',_utf8mb4'Rejected')))
            stmt.setString(1, status);

            if (approvedBy != null) {
                stmt.setInt(2, approvedBy);
            } else {
                stmt.setNull(2, java.sql.Types.INTEGER);
            }

            if (approvedOn != null) {
                stmt.setTimestamp(3, approvedOn);
            } else {
                stmt.setNull(3, java.sql.Types.TIMESTAMP);
            }

            stmt.setString(4, applicationId);

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }
    
    
    
    public List<LeaveApplicationDTO> getAllLeaveApplications() throws SQLException {
        List<LeaveApplicationDTO> applications = new ArrayList();
        String sql = "SELECT * FROM leave_applications";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                LeaveApplicationDTO dto = new LeaveApplicationDTO();
                dto.setApplicationId(rs.getString("application_id"));
                dto.setEmpId(rs.getString("empCode"));
                dto.setLeaveTypeId(rs.getInt("leave_type_id"));
                dto.setDtFrom(rs.getDate("dt_from"));
                dto.setDtTo(rs.getDate("dt_to"));
                dto.setDays(rs.getDouble("days"));
                dto.setPurpose(rs.getString("purpose"));
                dto.setStatus(rs.getString("status"));
                dto.setAppliedOn(rs.getTimestamp("applied_on"));
                dto.setApprovedOn(rs.getTimestamp("approved_on"));
                dto.setApprovedBy(rs.getInt("approved_by"));
                dto.setRemarks(rs.getString("remarks"));
                dto.setHalfDay(rs.getString("half_day"));
                dto.setisHalfDay(rs.getBoolean("isHalfDay"));
                dto.setSentTo(rs.getString("sent_to"));

                applications.add(dto);
            }
        }

        return applications;
    }
    

    public List<LeaveApplicationDTO> getAllLeaveApplicationsReportsTo(String sentTo) throws SQLException {
        List<LeaveApplicationDTO> applications = new ArrayList<>();
        String sql = "SELECT * FROM leave_applications WHERE sent_to = ? and status!='Approved'";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sentTo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LeaveApplicationDTO dto = new LeaveApplicationDTO();
                    dto.setApplicationId(rs.getString("application_id"));
                    dto.setEmpId(rs.getString("empCode")); // Make sure column name is correct
                    dto.setLeaveTypeId(rs.getInt("leave_type_id"));
                    dto.setDtFrom(rs.getDate("dt_from"));
                    dto.setDtTo(rs.getDate("dt_to"));
                    dto.setDays(rs.getDouble("days"));
                    dto.setPurpose(rs.getString("purpose"));
                    dto.setStatus(rs.getString("status"));
                    dto.setAppliedOn(rs.getTimestamp("applied_on"));
                    dto.setApprovedOn(rs.getTimestamp("approved_on"));
                    dto.setApprovedBy(rs.getInt("approved_by"));
                    dto.setRemarks(rs.getString("remarks"));
                    dto.setHalfDay(rs.getString("half_day"));
                    dto.setisHalfDay(rs.getBoolean("isHalfDay"));
                    dto.setSentTo(rs.getString("sent_to"));

                    applications.add(dto);
                }
            }
        }

        return applications;
    }

    
    
    public List<LeaveApplicationDTO> getAllApprovedLeaveApplicationsReportsTo(String sentTo) throws SQLException {
        List<LeaveApplicationDTO> applications = new ArrayList<>();
        String sql = "SELECT * FROM leave_applications WHERE sent_to = ? and status='Approved'";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sentTo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LeaveApplicationDTO dto = new LeaveApplicationDTO();
                    dto.setApplicationId(rs.getString("application_id"));
                    dto.setEmpId(rs.getString("empCode")); // Make sure column name is correct
                    dto.setLeaveTypeId(rs.getInt("leave_type_id"));
                    dto.setDtFrom(rs.getDate("dt_from"));
                    dto.setDtTo(rs.getDate("dt_to"));
                    dto.setDays(rs.getDouble("days"));
                    dto.setPurpose(rs.getString("purpose"));
                    dto.setStatus(rs.getString("status"));
                    dto.setAppliedOn(rs.getTimestamp("applied_on"));
                    dto.setApprovedOn(rs.getTimestamp("approved_on"));
                    dto.setApprovedBy(rs.getInt("approved_by"));
                    dto.setRemarks(rs.getString("remarks"));
                    dto.setHalfDay(rs.getString("half_day"));
                    dto.setisHalfDay(rs.getBoolean("isHalfDay"));
                    dto.setSentTo(rs.getString("sent_to"));

                    applications.add(dto);
                }
            }
        }

        return applications;
    }
    
    public static void main(String args[]) {
    	LeaveApplicationDAO obj=new LeaveApplicationDAO();
		/*
		 * try { //List<LeaveApplicationDTO>
		 * list=obj.getAllLeaveApplicationsReportsTo("1776");
		 * 
		 * 
		 * //for(LeaveApplicationDTO item:list) { //
		 * System.out.println(item.getApplicationId()); // }
		 * 
		 * 
		 * String dateString = "2025-11-04"; LocalDate date_from =
		 * LocalDate.parse(dateString);
		 * 
		 * String dateString2 = "2025-11-06"; LocalDate date_to =
		 * LocalDate.parse(dateString2);
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * } catch (SQLException e) { // TODO Auto-generated catch block
		 * e.printStackTrace(); }
		 */
    	
    }
    
    
    

    
    
}