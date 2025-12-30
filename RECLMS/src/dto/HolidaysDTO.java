package dto;


public class HolidaysDTO {
    private int serialNumber;
    private String holidayName;
    private java.sql.Date holidayDate;
    private String sakaDate;
    private String dayOfWeek;
    private String holidayType; // 'Full' or 'Restricted'
    private String description;
    private boolean isRecurring;
    private String country;
    private String state;
	/* private String financialYearId; */
    private java.sql.Timestamp createdAt;

    // Getters and Setters
    public int getSerialNumber() { return serialNumber; }
    public void setSerialNumber(int serialNumber) { this.serialNumber = serialNumber; }

    public String getHolidayName() { return holidayName; }
    public void setHolidayName(String holidayName) { this.holidayName = holidayName; }

    public java.sql.Date getHolidayDate() { return holidayDate; }
    public void setHolidayDate(java.sql.Date holidayDate) { this.holidayDate = holidayDate; }

    public String getSakaDate() { return sakaDate; }
    public void setSakaDate(String sakaDate) { this.sakaDate = sakaDate; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public String getHolidayType() { return holidayType; }
    public void setHolidayType(String holidayType) { this.holidayType = holidayType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isRecurring() { return isRecurring; }
    public void setRecurring(boolean isRecurring) { this.isRecurring = isRecurring; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

	/*
	 * public String getFinancialYearId() { return financialYearId; } public void
	 * setFinancialYearId(String financialYearId) { this.financialYearId =
	 * financialYearId; }
	 */

    public java.sql.Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.sql.Timestamp createdAt) { this.createdAt = createdAt; }
}