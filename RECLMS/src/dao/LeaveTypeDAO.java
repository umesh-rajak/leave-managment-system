package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.LeaveTypeDTO;

public class LeaveTypeDAO {

    public List<LeaveTypeDTO> getAllLeaveTypes() throws SQLException {
        List<LeaveTypeDTO> leaveTypes = new ArrayList<>();
        String sql = "SELECT * FROM leave_types";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                LeaveTypeDTO dto = new LeaveTypeDTO();
                dto.setLeaveTypeId(rs.getInt("leave_type_id"));
                dto.setName(rs.getString("name"));
                dto.setMaxDaysPerYear(rs.getInt("max_days_per_year"));
                dto.setCarryForward(rs.getBoolean("carry_forward"));
                dto.setDescription(rs.getString("description"));

                leaveTypes.add(dto);
            }
        }

        return leaveTypes;
    }

    public LeaveTypeDTO getLeaveTypeById(int leaveTypeId) throws SQLException {
        String sql = "SELECT * FROM leave_types WHERE leave_type_id = ?";
        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, leaveTypeId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    LeaveTypeDTO dto = new LeaveTypeDTO();
                    dto.setLeaveTypeId(rs.getInt("leave_type_id"));
                    dto.setName(rs.getString("name"));
                    dto.setMaxDaysPerYear(rs.getInt("max_days_per_year"));
                    dto.setCarryForward(rs.getBoolean("carry_forward"));
                    dto.setDescription(rs.getString("description"));
                    return dto;
                }
            }
        }

        return null;
    }
}