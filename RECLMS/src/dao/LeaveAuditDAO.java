package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.LeaveAuditDTO;

public class LeaveAuditDAO {

    public void insertAudit(LeaveAuditDTO audit) throws SQLException {
    	
    	Connection conn=ConnectionManager.getLeaveConnection();
    	
        String sql = "INSERT INTO leave_audit (emp_id, action, timestamp, performed_by, details,application_id) " +
                     "VALUES (?, ?, CURRENT_TIMESTAMP, ?, ?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, audit.getEmpId());
            stmt.setString(2, audit.getAction());
            stmt.setInt(3, audit.getPerformedBy());
            stmt.setString(4, audit.getDetails());
            stmt.setString(5, audit.getApplicationId());
            stmt.executeUpdate();
        }
    }
    
    

    public List<LeaveAuditDTO> getAuditsByPerformedBy(int performedBy) throws SQLException {
        List<LeaveAuditDTO> audits = new ArrayList();
        String sql = "SELECT * FROM leave_audit WHERE performed_by = ? ORDER BY timestamp DESC";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, performedBy);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LeaveAuditDTO dto = new LeaveAuditDTO();
                    dto.setAuditId(rs.getInt("audit_id"));
                    dto.setEmpId(rs.getInt("emp_id"));
                    dto.setAction(rs.getString("action"));
                    dto.setTimestamp(rs.getTimestamp("timestamp"));
                    dto.setPerformedBy(rs.getInt("performed_by"));
                    dto.setDetails(rs.getString("details"));
                    dto.setApplicationId(rs.getString("application_id"));

                    audits.add(dto);
                }
            }
        }

        return audits;
    }

    
}