package com.worksphere.worksphere_erp.controller;

import com.worksphere.worksphere_erp.entity.LeaveRequest;
import com.worksphere.worksphere_erp.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/leaves")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @GetMapping
    public String showLeavesPage(Model model) {
        model.addAttribute("leaves", leaveService.getAllLeaves());
        model.addAttribute("newLeave", new LeaveRequest());
        model.addAttribute("pendingCount", leaveService.countByStatus("PENDING"));
        model.addAttribute("approvedCount", leaveService.countByStatus("APPROVED"));
        model.addAttribute("rejectedCount", leaveService.countByStatus("REJECTED"));
        return "leaves";
    }

    @PostMapping("/apply")
    public String applyLeave(@ModelAttribute("newLeave") LeaveRequest leaveRequest) {
        leaveService.applyLeave(leaveRequest);
        return "redirect:/leaves";
    }

    @GetMapping("/approve/{id}")
    public String approveLeave(@PathVariable Long id) {
        leaveService.updateStatus(id, "APPROVED");
        return "redirect:/leaves";
    }

    @GetMapping("/reject/{id}")
    public String rejectLeave(@PathVariable Long id) {
        leaveService.updateStatus(id, "REJECTED");
        return "redirect:/leaves";
    }
}