package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.RestrictedHolidaysDTO;

public class RestrictedHolidaysDAO {
    private Connection connection;

    public RestrictedHolidaysDAO() {
        try {
			this.connection =ConnectionManager.getLeaveConnection();
		} catch (SQLException e) {
			System.out.println("Error in establishing connection");
			e.printStackTrace();
		}
    }
    
    
    public static void main(String args[]) {
    	
    	RestrictedHolidaysDAO rhObj=new RestrictedHolidaysDAO();
    	try {
			List<RestrictedHolidaysDTO> rhList=rhObj.getAllRestrictedHolidays();
			
			for(RestrictedHolidaysDTO rhItem:rhList) {
								
				System.out.println(rhItem.getHolidayName());
			}
			
			
		} catch (SQLException e) {
			System.out.println("Error in fetching RH list");
			e.printStackTrace();
		}
    	
    }

    public List<RestrictedHolidaysDTO> getAllRestrictedHolidays() throws SQLException {
        String query = "SELECT * FROM restricted_holidays";
        List<RestrictedHolidaysDTO> holidays = new ArrayList<>();

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
            	RestrictedHolidaysDTO holiday = new RestrictedHolidaysDTO();
                holiday.setSerialNumber(rs.getInt("SerialNumber"));
                holiday.setHolidayName(rs.getString("HolidayName"));
                holiday.setHolidayDate(rs.getDate("HolidayDate"));
                holiday.setSakaDate(rs.getString("SakaDate"));
                holiday.setDayOfWeek(rs.getString("DayOfWeek"));
                holiday.setDescription(rs.getString("Description"));
                holiday.setRecurring(rs.getBoolean("IsRecurring"));
                holiday.setCountry(rs.getString("Country"));
                holiday.setState(rs.getString("State"));
				/* holiday.setFinancialYearId(rs.getString("FinancialYearId")); */
                holiday.setCreatedAt(rs.getTimestamp("CreatedAt"));

                holidays.add(holiday);
            }
        }

        return holidays;
    }

    public void insertRestrictedHoliday(RestrictedHolidaysDTO holiday) throws SQLException {
        String query = "INSERT INTO restricted_holidays (HolidayName, HolidayDate, SakaDate, DayOfWeek, Description, IsRecurring, Country, State,  CreatedAt) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?,  ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, holiday.getHolidayName());
            pstmt.setDate(2, holiday.getHolidayDate());
            pstmt.setString(3, holiday.getSakaDate());
            pstmt.setString(4, holiday.getDayOfWeek());
            pstmt.setString(5, holiday.getDescription());
            pstmt.setBoolean(6, holiday.isRecurring());
            pstmt.setString(7, holiday.getCountry());
            pstmt.setString(8, holiday.getState());
			/* pstmt.setString(9, holiday.getFinancialYearId()); */
            pstmt.setTimestamp(9, holiday.getCreatedAt());

            pstmt.executeUpdate();
        }
    }

    // Add update and delete methods as needed
}