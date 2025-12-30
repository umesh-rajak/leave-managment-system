package dto;

public class EmployeeDTO {
    private String empCode;
    private String employeeName;
    private String division;
    private String designation;
    private String postName;
    private String mobileNo;
    private String emailAddress;
    private String gender;
    private String managerEmpCode;
    private String managerName;
    private String managerEmail;
    private String managerMobileNo;

    // Getters and Setters
    public String getEmpCode() { return empCode; }
    public void setEmpCode(String empCode) { this.empCode = empCode; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getDivision() { return division; }
    public void setDivision(String division) { this.division = division; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getPostName() { return postName; }
    public void setPostName(String postName) { this.postName = postName; }

    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getManagerEmpCode() { return managerEmpCode; }
    public void setManagerEmpCode(String managerEmpCode) { this.managerEmpCode = managerEmpCode; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }

    public String getManagerEmail() { return managerEmail; }
    public void setManagerEmail(String managerEmail) { this.managerEmail = managerEmail; }

    public String getManagerMobileNo() { return managerMobileNo; }
    public void setManagerMobileNo(String managerMobileNo) { this.managerMobileNo = managerMobileNo; }
}