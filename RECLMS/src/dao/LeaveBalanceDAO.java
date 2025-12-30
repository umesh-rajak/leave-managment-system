package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.EmployeeDTO;
import dto.LeaveBalanceDTO;


public class LeaveBalanceDAO {
    private Connection connection;

    public LeaveBalanceDAO() {
        try {
			this.connection = ConnectionManager.getLeaveConnection();
		} catch (SQLException e) {
			System.out.println("Error in establishing connection");
			e.printStackTrace();
		}
    }
    
    
    public static void callELCredit() {
        try {
            EmployeeDAO employeeDAO = new EmployeeDAO();
            List<EmployeeDTO> employeeList = employeeDAO.getAllEmployees();

            int leaveTypeId = 1; // EL
            int year = 2025;

            for (EmployeeDTO employee : employeeList) {
                System.out.println("Processing: " + employee.getEmployeeName());

                String empCode = employee.getEmpCode();

                // Fetch existing leave balance
                LeaveBalanceDTO existingBalance = new LeaveBalanceDAO().getLeaveBalance(empCode, leaveTypeId, year);

                // Prepare new leave balance DTO
                LeaveBalanceDTO newBalance = new LeaveBalanceDTO();
                newBalance.setEmpId(empCode);
                newBalance.setLeaveTypeId(leaveTypeId);
                newBalance.setYear(year);

                if (existingBalance != null && existingBalance.getOpeningBalance() != 0) {
                    double currBal = existingBalance.getOpeningBalance();
                    double usedBal = existingBalance.getUsed();

                    newBalance.setOpeningBalance(currBal + 15);
                    newBalance.setUsed(usedBal);
                    newBalance.setClosingBalance((currBal + 15) - usedBal);
                } else {
                    newBalance.setOpeningBalance(15);
                    newBalance.setUsed(0);
                    newBalance.setClosingBalance(15);
                }

                boolean success = new LeaveBalanceDAO().insertOrUpdateLeaveBalance(newBalance);

                if (success) {
                    System.out.println("Leave balance updated successfully for " + employee.getEmployeeName());
                } else {
                    System.out.println("Failed to update leave balance for " + employee.getEmployeeName());
                }
            }

        } catch (Exception e) {
            System.out.println("Something went wrong while processing leave balances.");
            e.printStackTrace();
        }
    }
    
    
    /*
    public static void callELCredit() {
        try {
            EmployeeDAO employeeDAO = new EmployeeDAO();
            
            LeaveBalanceDAO leaveBalanceDAO = new LeaveBalanceDAO();

            List<EmployeeDTO> employeeList = employeeDAO.getAllEmployees();
            int leaveTypeId = 1; // Assuming leave type ID is fixed
            int year = 2025;

            for (EmployeeDTO employee : employeeList) {
                System.out.println("Processing: " + employee.getEmployeeName());

                String empNmbr=employee.getEmpCode();
                // Fetch existing leave balance
                LeaveBalanceDTO existingBalance = leaveBalanceDAO.getLeaveBalance(empNmbr, leaveTypeId, year);

                // Prepare new leave balance DTO
                LeaveBalanceDTO newBalance = new LeaveBalanceDTO();
                newBalance.setEmpId(employee.getEmpCode());
                newBalance.setLeaveTypeId(leaveTypeId);
                newBalance.setYear(year);

                if (existingBalance != null && existingBalance.getOpeningBalance() != 0) {
                    double currBal = existingBalance.getOpeningBalance();
                    double usedBal = existingBalance.getUsed();

                    newBalance.setOpeningBalance(currBal + 15);
                    newBalance.setUsed(usedBal);
                    newBalance.setClosingBalance((currBal + 15) - usedBal);
                } else {
                    newBalance.setOpeningBalance(15);
                    newBalance.setUsed(0);
                    newBalance.setClosingBalance(15);
                }

                boolean success = leaveBalanceDAO.insertOrUpdateLeaveBalance(newBalance);

                if (success) {
                    System.out.println("Leave balance updated successfully for " + employee.getEmployeeName());
                } else {
                    System.out.println("Failed to update leave balance for " + employee.getEmployeeName());
                }
            }

        } catch (Exception e) {
            System.out.println("Something went wrong while processing leave balances.");
            e.printStackTrace();
        }
    	}
 
    
    
    
    
    public static void callHPLCredit() {
        try {
            EmployeeDAO employeeDAO = new EmployeeDAO();
            
            LeaveBalanceDAO leaveBalanceDAO = new LeaveBalanceDAO();

            List<EmployeeDTO> employeeList = employeeDAO.getAllEmployees();
            int leaveTypeId = 2; // Assuming leave type ID is fixed
            int year = 2025;

            for (EmployeeDTO employee : employeeList) {
                System.out.println("Processing: " + employee.getEmployeeName());

                // Fetch existing leave balance
                LeaveBalanceDTO existingBalance = leaveBalanceDAO.getLeaveBalance(employee.getEmpCode(), leaveTypeId, year);

                // Prepare new leave balance DTO
                LeaveBalanceDTO newBalance = new LeaveBalanceDTO();
                newBalance.setEmpId(employee.getEmpCode());
                newBalance.setLeaveTypeId(leaveTypeId);
                newBalance.setYear(year);

                if (existingBalance != null && existingBalance.getOpeningBalance() != 0) {
                    double currBal = existingBalance.getOpeningBalance();
                    double usedBal = existingBalance.getUsed();

                    newBalance.setOpeningBalance(currBal + 10);
                    newBalance.setUsed(usedBal);
                    newBalance.setClosingBalance((currBal + 10) - usedBal);
                } else {
                    newBalance.setOpeningBalance(10);
                    newBalance.setUsed(0);
                    newBalance.setClosingBalance(10);
                }

                boolean success = leaveBalanceDAO.insertOrUpdateLeaveBalance(newBalance);

                if (success) {
                    System.out.println("HPL Leave balance updated successfully for " + employee.getEmployeeName());
                } else {
                    System.out.println("Failed to update HPL leave balance for " + employee.getEmployeeName());
                }
            }

        } catch (Exception e) {
            System.out.println("Something went wrong while processing leave balances.");
            e.printStackTrace();
        }
    	}*/
    
    
    public static void callHPLCredit() {
        try {
            EmployeeDAO employeeDAO = new EmployeeDAO();
            List<EmployeeDTO> employeeList = employeeDAO.getAllEmployees();

            int leaveTypeId = 2; // HPL
            int year = 2025;

            for (EmployeeDTO employee : employeeList) {
                System.out.println("Processing: " + employee.getEmployeeName());

                String empCode = employee.getEmpCode();

                // Fetch existing leave balance
                LeaveBalanceDTO existingBalance = new LeaveBalanceDAO().getLeaveBalance(empCode, leaveTypeId, year);

                // Prepare new leave balance DTO
                LeaveBalanceDTO newBalance = new LeaveBalanceDTO();
                newBalance.setEmpId(empCode);
                newBalance.setLeaveTypeId(leaveTypeId);
                newBalance.setYear(year);

                if (existingBalance != null && existingBalance.getOpeningBalance() != 0) {
                    double currBal = existingBalance.getOpeningBalance();
                    double usedBal = existingBalance.getUsed();

                    newBalance.setOpeningBalance(currBal + 10);
                    newBalance.setUsed(usedBal);
                    newBalance.setClosingBalance((currBal + 10) - usedBal);
                } else {
                    newBalance.setOpeningBalance(10);
                    newBalance.setUsed(0);
                    newBalance.setClosingBalance(10);
                }

                boolean success = new LeaveBalanceDAO().insertOrUpdateLeaveBalance(newBalance);

                if (success) {
                    System.out.println("HPL Leave balance updated successfully for " + employee.getEmployeeName());
                } else {
                    System.out.println("Failed to update HPL leave balance for " + employee.getEmployeeName());
                }
            }

        } catch (Exception e) {
            System.out.println("Something went wrong while processing HPL leave balances.");
            e.printStackTrace();
        }
    }
    
    
    
    public static void callCLCredit() {
        try {
            EmployeeDAO employeeDAO = new EmployeeDAO();
            
            LeaveBalanceDAO leaveBalanceDAO = new LeaveBalanceDAO();

            List<EmployeeDTO> employeeList = employeeDAO.getAllEmployees();
            int leaveTypeId = 3; // Assuming leave type ID is fixed
            int year = 2025;

            for (EmployeeDTO employee : employeeList) {
                System.out.println("Processing: " + employee.getEmployeeName());

                // Fetch existing leave balance
                LeaveBalanceDTO existingBalance = leaveBalanceDAO.getLeaveBalance(employee.getEmpCode(), leaveTypeId, year);

                // Prepare new leave balance DTO
                LeaveBalanceDTO newBalance = new LeaveBalanceDTO();
                newBalance.setEmpId(employee.getEmpCode());
                newBalance.setLeaveTypeId(leaveTypeId);
                newBalance.setYear(year);

                if (existingBalance != null && existingBalance.getOpeningBalance() != 0) {
                    double currBal = existingBalance.getOpeningBalance();
                    double usedBal = existingBalance.getUsed();

                    newBalance.setOpeningBalance(currBal + 12);
                    newBalance.setUsed(usedBal);
                    newBalance.setClosingBalance((currBal + 12) - usedBal);
                } else {
                    newBalance.setOpeningBalance(12);
                    newBalance.setUsed(0);
                    newBalance.setClosingBalance(12);
                }

                boolean success = leaveBalanceDAO.insertOrUpdateLeaveBalance(newBalance);

                if (success) {
                    System.out.println("CL Leave balance updated successfully for " + employee.getEmployeeName());
                } else {
                    System.out.println("Failed to update CL leave balance for " + employee.getEmployeeName());
                }
            }

        } catch (Exception e) {
            System.out.println("Something went wrong while processing leave balances.");
            e.printStackTrace();
        }
    	}
    
    
    public static void callRHCredit() {
        try {
            EmployeeDAO employeeDAO = new EmployeeDAO();
            
            LeaveBalanceDAO leaveBalanceDAO = new LeaveBalanceDAO();

            List<EmployeeDTO> employeeList = employeeDAO.getAllEmployees();
            int leaveTypeId = 4; // Assuming leave type ID is fixed
            int year = 2025;

            for (EmployeeDTO employee : employeeList) {
                System.out.println("Processing: " + employee.getEmployeeName());

                // Fetch existing leave balance
                LeaveBalanceDTO existingBalance = leaveBalanceDAO.getLeaveBalance(employee.getEmpCode(), leaveTypeId, year);

                // Prepare new leave balance DTO
                LeaveBalanceDTO newBalance = new LeaveBalanceDTO();
                newBalance.setEmpId(employee.getEmpCode());
                newBalance.setLeaveTypeId(leaveTypeId);
                newBalance.setYear(year);

                if (existingBalance != null && existingBalance.getOpeningBalance() != 0) {
                    double currBal = existingBalance.getOpeningBalance();
                    double usedBal = existingBalance.getUsed();

                    newBalance.setOpeningBalance(currBal + 2);
                    newBalance.setUsed(usedBal);
                    newBalance.setClosingBalance((currBal + 2) - usedBal);
                } else {
                    newBalance.setOpeningBalance(2);
                    newBalance.setUsed(0);
                    newBalance.setClosingBalance(2);
                }

                boolean success = leaveBalanceDAO.insertOrUpdateLeaveBalance(newBalance);

                if (success) {
                    System.out.println("RH Leave balance updated successfully for " + employee.getEmployeeName());
                } else {
                    System.out.println("Failed to update RH leave balance for " + employee.getEmployeeName());
                }
            }

        } catch (Exception e) {
            System.out.println("Something went wrong while processing leave balances.");
            e.printStackTrace();
        }
    	}
    
    
    
    
    
    public static void main(String[] args) {
    	System.out.println("EL Credit JOB");
    	callELCredit();
    	
    	System.out.println("________________________________");
    	System.out.println("CL Credit JOB");
    	callCLCredit();
    	System.out.println("________________________________");
    	System.out.println("EL Credit JOB");
    	callHPLCredit();
    	System.out.println("________________________________");
    	System.out.println("RH Credit JOB");    	
    	callRHCredit();
    	
    	
    }
    
    

    
    /*
    public boolean insertLeaveBalance(LeaveBalanceDTO dto) throws SQLException {
        String sql = "INSERT INTO leave_balances (emp_id, leave_type_id, year, opening_balance, used, closing_balance) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, dto.getEmpId());
            stmt.setInt(2, dto.getLeaveTypeId());
            stmt.setInt(3, dto.getYear());
            stmt.setDouble(4, dto.getOpeningBalance());
            stmt.setDouble(5, dto.getUsed());
            stmt.setDouble(6, dto.getClosingBalance());

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        }
    }
    */
    
    /*
    public boolean insertOrUpdateLeaveBalance(LeaveBalanceDTO dto) throws SQLException {
        String sql = "INSERT INTO leave_balances (emp_id, leave_type_id, year, opening_balance, used, closing_balance) " +
                     "VALUES (?, ?, ?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE opening_balance = VALUES(opening_balance), used = VALUES(used), closing_balance = VALUES(closing_balance)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, dto.getEmpId());
            stmt.setInt(2, dto.getLeaveTypeId());
            stmt.setInt(3, dto.getYear());
            stmt.setDouble(4, dto.getOpeningBalance());
            stmt.setDouble(5, dto.getUsed());
            stmt.setDouble(6, dto.getClosingBalance());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        }
    }
    */
    
    
    
    /*
    public boolean insertOrUpdateLeaveBalance(LeaveBalanceDTO dto) throws SQLException {
        String sql = "INSERT INTO leave_balances (emp_id, leave_type_id, year, opening_balance, used, closing_balance) " +
                     "VALUES (?, ?, ?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE opening_balance = VALUES(opening_balance), used = VALUES(used), closing_balance = VALUES(closing_balance)";

        String auditSql = "INSERT INTO leave_balance_audit (emp_id, leave_type_id, year, opening_balance, used, closing_balance, action_type,changed_at ) " +
                          "VALUES (?, ?, ?, ?, ?, ?, ?,NOW())";

        try (
            PreparedStatement stmt = connection.prepareStatement(sql);
            PreparedStatement auditStmt = connection.prepareStatement(auditSql)
        ) {
            // Main leave balance insert/update
            stmt.setString(1, dto.getEmpId());
            stmt.setInt(2, dto.getLeaveTypeId());
            stmt.setInt(3, dto.getYear());
            stmt.setDouble(4, dto.getOpeningBalance());
            stmt.setDouble(5, dto.getUsed());
            stmt.setDouble(6, dto.getClosingBalance());

            int rowsAffected = stmt.executeUpdate();

            // Audit insert
            auditStmt.setString(1, dto.getEmpId());
            auditStmt.setInt(2, dto.getLeaveTypeId());
            auditStmt.setInt(3, dto.getYear());
            auditStmt.setDouble(4, dto.getOpeningBalance());
            auditStmt.setDouble(5, dto.getUsed());
            auditStmt.setDouble(6, dto.getClosingBalance());
            auditStmt.setString(7, rowsAffected == 1 ? "INSERT" : "UPDATE");

            auditStmt.executeUpdate();

            return rowsAffected > 0;
        }
    }
    
    */
    
    public boolean insertOrUpdateLeaveBalance(LeaveBalanceDTO dto) {
        String sql = "INSERT INTO leave_balances (emp_id, leave_type_id, year, opening_balance, used, closing_balance) " +
                     "VALUES (?, ?, ?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE opening_balance = VALUES(opening_balance), used = VALUES(used), closing_balance = VALUES(closing_balance)";

        String auditSql = "INSERT INTO leave_balance_audit (emp_id, leave_type_id, year, opening_balance, used, closing_balance, action_type, changed_at) " +
                          "VALUES (?, ?, ?, ?, ?, ?, ?, NOW())";

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            PreparedStatement auditStmt = conn.prepareStatement(auditSql)
        ) {
            // Main leave balance insert/update
            stmt.setString(1, dto.getEmpId());
            stmt.setInt(2, dto.getLeaveTypeId());
            stmt.setInt(3, dto.getYear());
            stmt.setDouble(4, dto.getOpeningBalance());
            stmt.setDouble(5, dto.getUsed());
            stmt.setDouble(6, dto.getClosingBalance());

            int rowsAffected = stmt.executeUpdate();

            // Audit insert
            auditStmt.setString(1, dto.getEmpId());
            auditStmt.setInt(2, dto.getLeaveTypeId());
            auditStmt.setInt(3, dto.getYear());
            auditStmt.setDouble(4, dto.getOpeningBalance());
            auditStmt.setDouble(5, dto.getUsed());
            auditStmt.setDouble(6, dto.getClosingBalance());
            auditStmt.setString(7, rowsAffected == 1 ? "INSERT" : "UPDATE");

            auditStmt.executeUpdate();

            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    
    
    /*
    public boolean updateLeaveBalance(LeaveBalanceDTO dto) throws SQLException {
        String sql = "UPDATE leave_balances SET opening_balance = ?, used = ?, closing_balance = ? WHERE emp_id = ? AND leave_type_id = ? AND year = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDouble(1, dto.getOpeningBalance());
            stmt.setDouble(2, dto.getUsed());
            stmt.setDouble(3, dto.getClosingBalance());
            stmt.setString(4, dto.getEmpId());
            stmt.setInt(5, dto.getLeaveTypeId());
            stmt.setInt(6, dto.getYear());

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }*/
    
    public boolean updateLeaveBalance(LeaveBalanceDTO dto) {
        String sql = "UPDATE leave_balances SET opening_balance = ?, used = ?, closing_balance = ? WHERE emp_id = ? AND leave_type_id = ? AND year = ?";

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setDouble(1, dto.getOpeningBalance());
            stmt.setDouble(2, dto.getUsed());
            stmt.setDouble(3, dto.getClosingBalance());
            stmt.setString(4, dto.getEmpId());
            stmt.setInt(5, dto.getLeaveTypeId());
            stmt.setInt(6, dto.getYear());

            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    

    /*
    public LeaveBalanceDTO getLeaveBalance(String empId, int leaveTypeId, int year) throws SQLException {
        String sql = "SELECT * FROM leave_balances WHERE emp_id = ? AND leave_type_id = ? AND year = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, empId);
            stmt.setInt(2, leaveTypeId);
            stmt.setInt(3, year);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new LeaveBalanceDTO(
                    rs.getString("emp_id"),
                    rs.getInt("leave_type_id"),
                    rs.getInt("year"),
                    rs.getDouble("opening_balance"),
                    rs.getDouble("used"),
                    rs.getDouble("closing_balance")
                );
            }
        }
        return null;
    }*/
    
    public LeaveBalanceDTO getLeaveBalance(String empId, int leaveTypeId, int year) {
        String sql = "SELECT * FROM leave_balances WHERE emp_id = ? AND leave_type_id = ? AND year = ?";

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, empId);
            stmt.setInt(2, leaveTypeId);
            stmt.setInt(3, year);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new LeaveBalanceDTO(
                        rs.getString("emp_id"),
                        rs.getInt("leave_type_id"),
                        rs.getInt("year"),
                        rs.getDouble("opening_balance"),
                        rs.getDouble("used"),
                        rs.getDouble("closing_balance")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
    
    /*

    public List<LeaveBalanceDTO> getAllLeaveBalances() throws SQLException {
        List<LeaveBalanceDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM leave_balances";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new LeaveBalanceDTO(
                    rs.getString("emp_id"),
                    rs.getInt("leave_type_id"),
                    rs.getInt("year"),
                    rs.getDouble("opening_balance"),
                    rs.getDouble("used"),
                    rs.getDouble("closing_balance")
                ));
            }
        }
        return list;
    }
    */
    
    public List<LeaveBalanceDTO> getAllLeaveBalances() {
        List<LeaveBalanceDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM leave_balances";

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                list.add(new LeaveBalanceDTO(
                    rs.getString("emp_id"),
                    rs.getInt("leave_type_id"),
                    rs.getInt("year"),
                    rs.getDouble("opening_balance"),
                    rs.getDouble("used"),
                    rs.getDouble("closing_balance")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    
    
    
    /*
    public List<LeaveBalanceDTO> getAllLeaveBalancesByUser(String empId) throws SQLException {
        List<LeaveBalanceDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM leave_balances WHERE emp_id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, empId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    LeaveBalanceDTO dto = new LeaveBalanceDTO(
                        rs.getString("emp_id"),
                        rs.getInt("leave_type_id"),
                        rs.getInt("year"),
                        rs.getDouble("opening_balance"),
                        rs.getDouble("used"),
                        rs.getDouble("closing_balance")
                    );
                    list.add(dto);
                }
            }
        }

        return list;
    }
    
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connection closed.");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection");
            e.printStackTrace();
        }
    }
*/
    
    public List<LeaveBalanceDTO> getAllLeaveBalancesByUser(String empId) {
        List<LeaveBalanceDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM leave_balances WHERE emp_id = ?";

        try (
            Connection conn = ConnectionManager.getLeaveConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, empId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new LeaveBalanceDTO(
                        rs.getString("emp_id"),
                        rs.getInt("leave_type_id"),
                        rs.getInt("year"),
                        rs.getDouble("opening_balance"),
                        rs.getDouble("used"),
                        rs.getDouble("closing_balance")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    
    
}