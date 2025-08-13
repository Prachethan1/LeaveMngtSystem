package com.leave.leavemanagement.dto;

public class LeaveBalanceResponse {

    private Long employeeId;
    private Integer entitlementDays;
    private Integer approvedDays;
    private Integer pendingDays;
    private Integer availableDays;

    public LeaveBalanceResponse() {}

    public LeaveBalanceResponse(Long employeeId, Integer entitlementDays,
                                Integer approvedDays, Integer pendingDays, Integer availableDays) {
        this.employeeId = employeeId;
        this.entitlementDays = entitlementDays;
        this.approvedDays = approvedDays;
        this.pendingDays = pendingDays;
        this.availableDays = availableDays;
    }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public Integer getEntitlementDays() { return entitlementDays; }
    public void setEntitlementDays(Integer entitlementDays) { this.entitlementDays = entitlementDays; }

    public Integer getApprovedDays() { return approvedDays; }
    public void setApprovedDays(Integer approvedDays) { this.approvedDays = approvedDays; }

    public Integer getPendingDays() { return pendingDays; }
    public void setPendingDays(Integer pendingDays) { this.pendingDays = pendingDays; }

    public Integer getAvailableDays() { return availableDays; }
    public void setAvailableDays(Integer availableDays) { this.availableDays = availableDays; }
}
