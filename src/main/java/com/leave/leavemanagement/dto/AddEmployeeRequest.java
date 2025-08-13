package com.leave.leavemanagement.dto;

import com.leave.leavemanagement.model.Department;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class AddEmployeeRequest {

    @NotBlank
    @Size(max = 120)
    private String name;

    @NotBlank
    @Email
    @Size(max = 160)
    private String email;

    @NotNull
    private Department department;

    @NotNull
    private LocalDate joiningDate;

    @Min(0)
    @Max(365)
    private Integer annualLeaveEntitlementDays;

    public AddEmployeeRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }

    public Integer getAnnualLeaveEntitlementDays() { return annualLeaveEntitlementDays; }
    public void setAnnualLeaveEntitlementDays(Integer annualLeaveEntitlementDays) {
        this.annualLeaveEntitlementDays = annualLeaveEntitlementDays;
    }
}
