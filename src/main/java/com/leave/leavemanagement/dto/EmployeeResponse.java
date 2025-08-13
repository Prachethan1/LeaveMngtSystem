package com.leave.leavemanagement.dto;

import com.leave.leavemanagement.model.Department;

import java.time.LocalDate;

public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private Department department;
    private LocalDate joiningDate;
    private Integer annualLeaveEntitlementDays;

    public EmployeeResponse() {}

    public EmployeeResponse(Long id, String name, String email, Department department,
                            LocalDate joiningDate, Integer annualLeaveEntitlementDays) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.joiningDate = joiningDate;
        this.annualLeaveEntitlementDays = annualLeaveEntitlementDays;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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