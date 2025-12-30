package dto;

public class LeaveApplicationWithAuditDTO {

	private LeaveApplicationDTO application;
    private LeaveAuditDTO audit;
	public LeaveApplicationDTO getApplication() {
		return application;
	}
	public void setApplication(LeaveApplicationDTO application) {
		this.application = application;
	}
	public LeaveAuditDTO getAudit() {
		return audit;
	}
	public void setAudit(LeaveAuditDTO audit) {
		this.audit = audit;
	}
	public LeaveApplicationWithAuditDTO(LeaveApplicationDTO application, LeaveAuditDTO audit) {
		super();
		this.application = application;
		this.audit = audit;
	}
	public LeaveApplicationWithAuditDTO() {
		super();
	
	}

}
