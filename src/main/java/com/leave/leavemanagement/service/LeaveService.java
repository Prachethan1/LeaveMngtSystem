package com.leave.leavemanagement.service;

import com.leave.leavemanagement.dto.*;
import com.leave.leavemanagement.exception.ResourceNotFoundException;
import com.leave.leavemanagement.model.Employee;
import com.leave.leavemanagement.model.Leave;
import com.leave.leavemanagement.model.LeaveStatus;
import com.leave.leavemanagement.repository.EmployeeRepository;
import com.leave.leavemanagement.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class LeaveService {

    private final EmployeeRepository employeeRepo;
    private final LeaveRepository leaveRepo;

    public LeaveService(EmployeeRepository employeeRepo, LeaveRepository leaveRepo) {
        this.employeeRepo = employeeRepo;
        this.leaveRepo = leaveRepo;
    }

    public EmployeeResponse addEmployee(AddEmployeeRequest req) {
        Employee emp = new Employee();
        emp.setName(req.getName());
        emp.setEmail(req.getEmail());
        emp.setDepartment(req.getDepartment());
        emp.setJoiningDate(req.getJoiningDate());
        emp.setAnnualLeaveEntitlementDays(req.getAnnualLeaveEntitlementDays());
        emp = employeeRepo.save(emp);
        return new EmployeeResponse(emp.getId(), emp.getName(), emp.getEmail(), emp.getDepartment(),
                emp.getJoiningDate(), emp.getAnnualLeaveEntitlementDays());
    }

    public LeaveResponse applyLeave(ApplyLeaveRequest req) {
        Employee emp = employeeRepo.findById(req.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        Leave leave = new Leave();
        leave.setEmployeeId(emp.getId());
        leave.setStartDate(req.getStartDate());
        leave.setEndDate(req.getEndDate());
        leave.setDays((int) (req.getEndDate().toEpochDay() - req.getStartDate().toEpochDay()) + 1);
        leave.setReason(req.getReason());
        leave.setStatus(LeaveStatus.PENDING);
        leave.setCreatedAt(OffsetDateTime.now());
        leave = leaveRepo.save(leave);

        return new LeaveResponse(leave.getId(), leave.getEmployeeId(), leave.getStartDate(), leave.getEndDate(),
                leave.getDays(), leave.getStatus(), leave.getReason(), leave.getApprover(),
                leave.getCreatedAt(), leave.getDecisionAt());
    }

    public LeaveResponse approveLeave(Long leaveId, DecisionRequest req) {
        Leave leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

        leave.setStatus(LeaveStatus.APPROVED);
        leave.setApprover(req.getApproverName());
        leave.setDecisionAt(OffsetDateTime.now());
        leave = leaveRepo.save(leave);

        return new LeaveResponse(leave.getId(), leave.getEmployeeId(), leave.getStartDate(), leave.getEndDate(),
                leave.getDays(), leave.getStatus(), leave.getReason(), leave.getApprover(),
                leave.getCreatedAt(), leave.getDecisionAt());
    }

    public LeaveResponse rejectLeave(Long leaveId, DecisionRequest req) {
        Leave leave = leaveRepo.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

        leave.setStatus(LeaveStatus.REJECTED);
        leave.setApprover(req.getApproverName());
        leave.setDecisionAt(OffsetDateTime.now());
        leave = leaveRepo.save(leave);

        return new LeaveResponse(leave.getId(), leave.getEmployeeId(), leave.getStartDate(), leave.getEndDate(),
                leave.getDays(), leave.getStatus(), leave.getReason(), leave.getApprover(),
                leave.getCreatedAt(), leave.getDecisionAt());
    }

    public LeaveBalanceResponse getLeaveBalance(Long employeeId) {
        Employee emp = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        List<Leave> approved = leaveRepo.findByEmployeeIdAndStatus(employeeId, LeaveStatus.APPROVED);
        List<Leave> pending = leaveRepo.findByEmployeeIdAndStatus(employeeId, LeaveStatus.PENDING);

        int approvedDays = approved.stream().mapToInt(Leave::getDays).sum();
        int pendingDays = pending.stream().mapToInt(Leave::getDays).sum();
        int availableDays = emp.getAnnualLeaveEntitlementDays() - approvedDays;

        return new LeaveBalanceResponse(employeeId, emp.getAnnualLeaveEntitlementDays(),
                approvedDays, pendingDays, availableDays);
    }
}
