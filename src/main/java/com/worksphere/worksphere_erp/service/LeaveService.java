package com.worksphere.worksphere_erp.service;

import com.worksphere.worksphere_erp.entity.LeaveRequest;
import com.worksphere.worksphere_erp.repository.LeaveRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @PostConstruct
    public void initDefaultLeaves() {
        if (leaveRepository.count() == 0) {
            leaveRepository.save(new LeaveRequest(null, "Harsh Vardhan", "Casual Leave", LocalDate.now().plusDays(2), LocalDate.now().plusDays(4), "Family Function", "PENDING"));
            leaveRepository.save(new LeaveRequest(null, "Amit Sharma", "Sick Leave", LocalDate.now().minusDays(1), LocalDate.now(), "Fever and Rest", "APPROVED"));
        }
    }

    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

    public void applyLeave(LeaveRequest leave) {
        if (leave.getStatus() == null) {
            leave.setStatus("PENDING");
        }
        leaveRepository.save(leave);
    }

    public void updateStatus(Long id, String status) {
        leaveRepository.findById(id).ifPresent(leave -> {
            leave.setStatus(status);
            leaveRepository.save(leave);
        });
    }

    public long countByStatus(String status) {
        return leaveRepository.findByStatus(status).size();
    }
}