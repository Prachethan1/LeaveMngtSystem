package com.leave.leavemanagement.repository;

import com.leave.leavemanagement.model.Leave;
import com.leave.leavemanagement.model.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {
    List<Leave> findByEmployeeId(Long employeeId);
    List<Leave> findByEmployeeIdAndStatus(Long employeeId, LeaveStatus status);
}
