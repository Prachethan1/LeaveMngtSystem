package com.leave.leavemanagement.dto;

import com.leave.leavemanagement.model.LeaveStatus;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public class LeaveResponse {

    private Long id;
    private Long employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer days;
    private LeaveStatus status;
    private String reason;
    private String approver;
    private OffsetDateTime createdAt;
    private OffsetDateTime decisionAt;

    public LeaveResponse() {}

    public LeaveResponse(Long id, Long employeeId, LocalDate startDate, LocalDate endDate,
                         Integer days, LeaveStatus status, String reason, String approver,
                         OffsetDateTime createdAt, OffsetDateTime decisionAt) {
        this.id = id;
        this.employeeId = employeeId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.days = days;
        this.status = status;
        this.reason = reason;
        this.approver = approver;
        this.createdAt = createdAt;
        this.decisionAt = decisionAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getDays() { return days; }
    public void setDays(Integer days) { this.days = days; }

    public LeaveStatus getStatus() { return status; }
    public void setStatus(LeaveStatus status) { this.status = status; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getApprover() { return approver; }
    public void setApprover(String approver) { this.approver = approver; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getDecisionAt() { return decisionAt; }
    public void setDecisionAt(OffsetDateTime decisionAt) { this.decisionAt = decisionAt; }
}