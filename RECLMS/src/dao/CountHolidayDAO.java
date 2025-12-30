package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import connection.ConnectionManager;

public class CountHolidayDAO {
	
	
	static Connection connection=null;

	public static int countWeekdayHolidaysFromDB(LocalDate startDate, LocalDate endDate) throws SQLException {
	    String sql = "SELECT COUNT(*) AS HolidayCount " +
	                 "FROM lms.holidays " +
	                 "WHERE HolidayDate BETWEEN ? AND ? " +
	                 "AND DayOfWeek NOT IN ('Saturday','Sunday')";

	    
	    
	    connection=ConnectionManager.getLeaveConnection();
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        stmt.setDate(1, java.sql.Date.valueOf(startDate));
	        stmt.setDate(2, java.sql.Date.valueOf(endDate));

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt("HolidayCount");
	            }
	        }
	    }

	    return 0; 
	}
	
	public static int countWeekdayHolidaysFromRHDB(LocalDate startDate, LocalDate endDate) throws SQLException {
	    String sql = "SELECT COUNT(*) AS HolidayCount " +
	                 "FROM lms.restricted_holidays " +
	                 "WHERE HolidayDate BETWEEN ? AND ? " +
	                 "AND DayOfWeek NOT IN ('Saturday','Sunday')";

	    
	    
	    connection=ConnectionManager.getLeaveConnection();
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        stmt.setDate(1, java.sql.Date.valueOf(startDate));
	        stmt.setDate(2, java.sql.Date.valueOf(endDate));

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt("HolidayCount");
	            }
	        }
	    }

	    return 0; 
	}
	
	public static void main(String args[]) {
		
	    String dtFromStr = "2025-10-01";
        String dtToStr = "2025-10-31";

        LocalDate fromDate = LocalDate.parse(dtFromStr);
        LocalDate toDate = LocalDate.parse(dtToStr);

        int weekends = 0;
		try {
			weekends = countWeekdayHolidaysFromDB(fromDate, toDate);
		} catch (SQLException e) {
			System.out.println("Error while fetching holidays");
			e.printStackTrace();
		}
        System.out.println("Total Saturdays and Sundays: " + weekends);
		
		
		
		
	}
	
	
	
	
	
}


