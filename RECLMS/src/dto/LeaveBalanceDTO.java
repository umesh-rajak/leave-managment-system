package dto;

public class LeaveBalanceDTO {
    private String empId;
    private int leaveTypeId;
    private int year;
    private double openingBalance;
    private double used;
    private double closingBalance;

    public LeaveBalanceDTO() {}

    public LeaveBalanceDTO(String empId, int leaveTypeId, int year, double openingBalance, double used, double closingBalance) {
        this.empId = empId;
        this.leaveTypeId = leaveTypeId;
        this.year = year;
        this.openingBalance = openingBalance;
        this.used = used;
        this.closingBalance = closingBalance;
    }


    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public int getLeaveTypeId() { return leaveTypeId; }
    public void setLeaveTypeId(int leaveTypeId) { this.leaveTypeId = leaveTypeId; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getOpeningBalance() { return openingBalance; }
    public void setOpeningBalance(double openingBalance) { this.openingBalance = openingBalance; }

    public double getUsed() { return used; }
    public void setUsed(double used) { this.used = used; }

    public double getClosingBalance() { return closingBalance; }
    public void setClosingBalance(double closingBalance) { this.closingBalance = closingBalance; }
}
