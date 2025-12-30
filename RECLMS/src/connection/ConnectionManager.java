package connection;

import java.sql.*;
import java.util.ResourceBundle;

public class ConnectionManager {

	

	static ResourceBundle config = ResourceBundle.getBundle("resources.config");
	String admin = config.getString("ADMIN");
	public static String COMMON_DB_URL=config.getString("COMMON_DB_URL");	
	public static String PRINTER_DB_URL=config.getString("PRINTER_DB_URL");
	public static String REQUEST_DB_URL=config.getString("REQUEST_DB_URL");
	public static String LEAVE_DB_URL=config.getString("LEAVE_DB_URL");
	
	public static String DB_USER=config.getString("DB_USER");
	public static String DB_PASSWORD=config.getString("DB_PASSWORD");
	

	
	/*

    private static final String COMMON_DB_URL = "jdbc:mysql://localhost:3306/common";
    private static final String PRINTER_DB_URL = "jdbc:mysql://localhost:3306/printercartridge";
    private static final String REQUEST_DB_URL = "jdbc:mysql://localhost:3306/common_requests";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "mysqldbpassword@123";

	*/
    
    public static void main(String[] args) {
    	
    	
    	/*
        System.out.println("Connection Manager Class called...");
        String query = "SELECT * FROM employee_identity_card";

        try (Connection conn = getRequestDBConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

        	
            while (rs.next()) {
            	
            	
            	
               // String name = rs.getString("first_name"); // Adjust column name as needed
               // System.out.println(name);
            	System.out.println("asdhfahs");
            	System.out.println(rs.getString(1));
            }

        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
        }*/
    	
    	try {
			Connection conn = getLeaveConnection();
			
			System.out.println(conn);
		} catch (SQLException e) {
			System.out.println("Error in establishing connections");
			e.printStackTrace();
		}
    	
    }

    public static Connection getConnection() throws SQLException {
        return createConnection(PRINTER_DB_URL);
    }
    
    public static Connection getLeaveConnection() throws SQLException {
        return createConnection(LEAVE_DB_URL);
    }
    
    
    public static Connection getRequestDBConnection() throws SQLException {
        return createConnection(REQUEST_DB_URL);
    }

    public static Connection getCommonConnection() throws SQLException {
        return createConnection(COMMON_DB_URL);
    }

    private static Connection createConnection(String dbURL) throws SQLException {
    	
    	
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(dbURL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC Driver not found", e);
        }
    }
}