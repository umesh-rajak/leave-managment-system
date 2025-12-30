package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionManager;
import dto.HolidaysDTO;

public class HolidaysDAO {
    private Connection connection;

    public HolidaysDAO() {
        try {
			this.connection =ConnectionManager.getLeaveConnection();
		
			
		} catch (SQLException e) {
			System.out.println("Error in establishing connection");
			e.printStackTrace();
		}
    }
    
    public static void main(String args[]) {
    	
    	HolidaysDAO obj=new HolidaysDAO();
		List<HolidaysDTO> list;
		try {
			list = obj.getAllHolidays();
			for(HolidaysDTO item:list) {
				
				
				System.out.println(item.getHolidayName());
			}
			
		} catch (SQLException e) {
			System.out.println("Something went wrong!!!");
			e.printStackTrace();
		}
		
		
	
    	
    	
    }
    
    

    public List<HolidaysDTO> getAllHolidays() throws SQLException {
        String query = "SELECT * FROM holidays";
        List<HolidaysDTO> holidays = new ArrayList<>();

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                HolidaysDTO holiday = new HolidaysDTO();
                holiday.setSerialNumber(rs.getInt("SerialNumber"));
                holiday.setHolidayName(rs.getString("HolidayName"));
                holiday.setHolidayDate(rs.getDate("HolidayDate"));
                holiday.setSakaDate(rs.getString("SakaDate"));
                holiday.setDayOfWeek(rs.getString("DayOfWeek"));
                holiday.setHolidayType(rs.getString("HolidayType"));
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

    public void insertHoliday(HolidaysDTO holiday) throws SQLException {
        String query = "INSERT INTO holidays (HolidayName, HolidayDate, SakaDate, DayOfWeek, HolidayType, Description, IsRecurring, Country, State,  CreatedAt) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, holiday.getHolidayName());
            pstmt.setDate(2, holiday.getHolidayDate());
            pstmt.setString(3, holiday.getSakaDate());
            pstmt.setString(4, holiday.getDayOfWeek());
            pstmt.setString(5, holiday.getHolidayType());
            pstmt.setString(6, holiday.getDescription());
            pstmt.setBoolean(7, holiday.isRecurring());
            pstmt.setString(8, holiday.getCountry());
            pstmt.setString(9, holiday.getState());
			/* pstmt.setString(10, holiday.getFinancialYearId()); */
            pstmt.setTimestamp(10, holiday.getCreatedAt());

            pstmt.executeUpdate();
        }
    }

    
}