package com.leave.leavemanagement.dto;

import jakarta.validation.constraints.NotBlank;

public class DecisionRequest {

    @NotBlank
    private String approverName;

    public DecisionRequest() {}

    public String getApproverName() { return approverName; }
    public void setApproverName(String approverName) { this.approverName = approverName; }
}
