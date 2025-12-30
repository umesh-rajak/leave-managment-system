package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.LeaveApplicationDTO;
import dto.LeaveApplicationWithAuditDTO;
import dto.LeaveAuditDTO;

public class LeaveApplicationWithAuditDAO {
	Connection conn=null;
	
	public LeaveApplicationWithAuditDAO(){
		
		try {
			conn=ConnectionManager.getLeaveConnection();
		} catch (SQLException e) {
			System.out.println("Error in establishing connection");
			e.printStackTrace();
		}
		
	}
	
	public List<LeaveApplicationWithAuditDTO> getLeaveApplicationsWithAudit(String employeeId) throws SQLException {
	    String sql = "SELECT a.*, au.* FROM leave_applications a " +
	                 "JOIN leave_audit au ON a.application_id = au.application_id " +
	                 "WHERE a.empCode = ?";

	    List<LeaveApplicationWithAuditDTO> result = new ArrayList<>();

	    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
	        stmt.setString(1, employeeId);
	        try (ResultSet rs = stmt.executeQuery()) {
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
	                LeaveAuditDTO audit=new LeaveAuditDTO();
	                audit.setAuditId(rs.getInt("audit_id"));
	                audit.setEmpId(rs.getInt("emp_id"));
	                audit.setAction(rs.getString("action"));
	                audit.setTimestamp(rs.getTimestamp("timestamp"));
	                audit.setPerformedBy(rs.getInt("performed_by"));
	                audit.setDetails(rs.getString("details"));
	                audit.setApplicationId(rs.getString("application_id"));

	                

	                LeaveApplicationWithAuditDTO combined = new LeaveApplicationWithAuditDTO();
	                combined.setApplication(dto);
	                combined.setAudit(audit);

	                result.add(combined);
	            }
	        }
	    }

	    return result;
	}
	

}
