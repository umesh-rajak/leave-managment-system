package dto;

/*public class LeaveApplicationDTO {

}

*/
public class LeaveApplicationDTO {
    private String applicationId;
    private String empId;
    private int leaveTypeId;
    private java.sql.Date dtFrom;
    private java.sql.Date dtTo;
    private double days;
    private String purpose;
    private String status;
    private java.sql.Timestamp appliedOn;
    private java.sql.Timestamp approvedOn;
    private int approvedBy;
    private String remarks;
    private String halfDay;
    boolean isHalfDay;
    String sentTo;
    
    

    

    public String getSentTo() {
		return sentTo;
	}
	public void setSentTo(String sentTo) {
		this.sentTo = sentTo;
	}
	public void setHalfDay(boolean isHalfDay) {
		this.isHalfDay = isHalfDay;
	}
	public boolean isHalfDay() {
		return isHalfDay;
	}
	public void setisHalfDay(boolean isHalfDay) {
		this.isHalfDay = isHalfDay;
	}
	// Getters and Setters
    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public int getLeaveTypeId() { return leaveTypeId; }
    public void setLeaveTypeId(int leaveTypeId) { this.leaveTypeId = leaveTypeId; }

    public java.sql.Date getDtFrom() { return dtFrom; }
    public void setDtFrom(java.sql.Date dtFrom) { this.dtFrom = dtFrom; }

    public java.sql.Date getDtTo() { return dtTo; }
    public void setDtTo(java.sql.Date dtTo) { this.dtTo = dtTo; }

    public double getDays() { return days; }
    public void setDays(double days) { this.days = days; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public java.sql.Timestamp getAppliedOn() { return appliedOn; }
    public void setAppliedOn(java.sql.Timestamp appliedOn) { this.appliedOn = appliedOn; }

    public java.sql.Timestamp getApprovedOn() { return approvedOn; }
    public void setApprovedOn(java.sql.Timestamp approvedOn) { this.approvedOn = approvedOn; }

    public int getApprovedBy() { return approvedBy; }
    public void setApprovedBy(int approvedBy) { this.approvedBy = approvedBy; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getHalfDay() { return halfDay; }
    public void setHalfDay(String halfDay) { this.halfDay = halfDay; }

}