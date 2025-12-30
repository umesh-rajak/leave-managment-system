package dao;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.EmployeeDTO;

public class EmployeeDAO {
    private Connection connection;
    
    
    
    public static void main(String args[]) {
    	String employeeId="1953";
    	
    	EmployeeDAO empObj=new EmployeeDAO();
		EmployeeDTO empData=null;
		try {
		//	empData=empObj.getEmployeeById(employeeId);
			
			List<EmployeeDTO> empDataList=empObj.getAllEmployees();
			
			for (EmployeeDTO obj:empDataList) {
				System.out.println(obj.getEmployeeName());
				
			}
			
		} catch (SQLException e) {
			System.out.println("SendTonerRequest Servlet : Some error occured in fetching employee data");
			e.printStackTrace();
		}
		
		/*
		 * String managerStaffID=empData.getManagerEmpCode();
		 * 
		 * 
		 * System.out.println(managerStaffID);
		 */
    }

    public EmployeeDAO() {
    	
    	  try {
  			this.connection = ConnectionManager.getLeaveConnection();
  		} catch (SQLException e) {
  			System.out.println("EmployeeDAO: There is some issue in calling connection from connection manager");
  			e.printStackTrace();
  		}
    	
		/* this.connection = connection; */
    }
    
    
    public boolean insertEmployee(EmployeeDTO empDTO) {
        boolean success = false;
        String sql = "INSERT INTO employeemaster (EmpCode, EmployeeName, Division, Designation, PostName, " +
                     "MobileNo, EmailAddress, Gender, ManagerEmpCode, ManagerName, ManagerEmail, ManagerMobileNo) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empDTO.getEmpCode());
            ps.setString(2, empDTO.getEmployeeName());
            ps.setString(3, empDTO.getDivision());
            ps.setString(4, empDTO.getDesignation());
            ps.setString(5, empDTO.getPostName());
            ps.setString(6, empDTO.getMobileNo());
            ps.setString(7, empDTO.getEmailAddress());
            ps.setString(8, empDTO.getGender());
            ps.setString(9, empDTO.getManagerEmpCode());
            ps.setString(10, empDTO.getManagerName());
            ps.setString(11, empDTO.getManagerEmail());
            ps.setString(12, empDTO.getManagerMobileNo());

            int rowsInserted = ps.executeUpdate();
            success = rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return success;
    }
    
    
    public boolean updateEmployee(EmployeeDTO empDTO) {
        boolean success = false;
        String sql = "UPDATE employeemaster SET "
                   + "EmployeeName = ?, Division = ?, Designation = ?, PostName = ?, "
                   + "MobileNo = ?, EmailAddress = ?, Gender = ?, "
                   + "ManagerEmpCode = ?, ManagerName = ?, ManagerEmail = ?, ManagerMobileNo = ? "
                   + "WHERE EmpCode = ?";

        try (Connection conn = ConnectionManager.getLeaveConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empDTO.getEmployeeName());
            ps.setString(2, empDTO.getDivision());
            ps.setString(3, empDTO.getDesignation());
            ps.setString(4, empDTO.getPostName());
            ps.setString(5, empDTO.getMobileNo());
            ps.setString(6, empDTO.getEmailAddress());
            ps.setString(7, empDTO.getGender());
            ps.setString(8, empDTO.getManagerEmpCode());
            ps.setString(9, empDTO.getManagerName());
            ps.setString(10, empDTO.getManagerEmail());
            ps.setString(11, empDTO.getManagerMobileNo());
            ps.setString(12, empDTO.getEmpCode());

            int rowsAffected = ps.executeUpdate();
            success = rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return success;
    }
    

    public EmployeeDTO getEmployeeById(String empCode) throws SQLException {
        String query = "SELECT * FROM EmployeeMaster WHERE EmpCode = ?";
        try (
        		
        		Connection conn = ConnectionManager.getLeaveConnection();
        		
        		PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, empCode);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapRowToEmployee(rs);
            }
        }
        return null;
    }

    public List<EmployeeDTO> getAllEmployees() throws SQLException {
        List<EmployeeDTO> employees = new ArrayList<>();
        String query = "SELECT * FROM EmployeeMaster";
        try (
        		
        		Connection conn = ConnectionManager.getLeaveConnection();
        		Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                employees.add(mapRowToEmployee(rs));
            }
        }
        return employees;
    }

    private EmployeeDTO mapRowToEmployee(ResultSet rs) throws SQLException {
        EmployeeDTO emp = new EmployeeDTO();
        emp.setEmpCode(rs.getString("EmpCode"));
        emp.setEmployeeName(rs.getString("EmployeeName"));
        emp.setDivision(rs.getString("Division"));
        emp.setDesignation(rs.getString("Designation"));
        emp.setPostName(rs.getString("PostName"));
        emp.setMobileNo(rs.getString("MobileNo"));
        emp.setEmailAddress(rs.getString("EmailAddress"));
        emp.setGender(rs.getString("Gender"));
        emp.setManagerEmpCode(rs.getString("ManagerEmpCode"));
        emp.setManagerName(rs.getString("ManagerName"));
        emp.setManagerEmail(rs.getString("ManagerEmail"));
        emp.setManagerMobileNo(rs.getString("ManagerMobileNo"));
        return emp;
    }
}