package com.leave.leavemanagement.controller;

import com.leave.leavemanagement.dto.*;
import com.leave.leavemanagement.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LeaveController {

    private final LeaveService service;

    public LeaveController(LeaveService service) {
        this.service = service;
    }

    @PostMapping("/employees")
    public EmployeeResponse addEmployee(@Valid @RequestBody AddEmployeeRequest req) {
        return service.addEmployee(req);
    }

    @PostMapping("/leaves")
    public LeaveResponse applyLeave(@Valid @RequestBody ApplyLeaveRequest req) {
        return service.applyLeave(req);
    }

    @PostMapping("/leaves/{id}/approve")
    public LeaveResponse approveLeave(@PathVariable Long id, @Valid @RequestBody DecisionRequest req) {
        return service.approveLeave(id, req);
    }

    @PostMapping("/leaves/{id}/reject")
    public LeaveResponse rejectLeave(@PathVariable Long id, @Valid @RequestBody DecisionRequest req) {
        return service.rejectLeave(id, req);
    }

    @GetMapping("/employees/{id}/balance")
    public LeaveBalanceResponse getBalance(@PathVariable Long id) {
        return service.getLeaveBalance(id);
    }
}