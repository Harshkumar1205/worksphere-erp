package com.worksphere.worksphere_erp.controller;

import com.worksphere.worksphere_erp.repository.AssetRepository;
import com.worksphere.worksphere_erp.repository.EmployeeRepository;
import com.worksphere.worksphere_erp.repository.LeaveRepository;
import com.worksphere.worksphere_erp.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class DashboardController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/dashboard")
    public String showDashboard(Model model, Principal principal) {
        // Logged-in username
        String username = (principal != null) ? principal.getName() : "Admin";
        model.addAttribute("username", username);

        // 1. Live Total Employees Count
        long totalEmployees = employeeRepository.count();
        model.addAttribute("employeeCount", totalEmployees);

        // 2. Live Assigned Assets Count (agar status 'Allocated' ya 'Assigned' hai)
        long assignedAssets = assetRepository.findAll().stream()
                .filter(a -> "Allocated".equalsIgnoreCase(a.getStatus()) || "Assigned".equalsIgnoreCase(a.getStatus()))
                .count();
        model.addAttribute("assignedAssetsCount", assignedAssets);

        // 3. Live Pending Leaves Count
        long pendingLeaves = leaveRepository.findByStatus("PENDING").size();
        model.addAttribute("pendingLeaveCount", pendingLeaves);

        // 4. Live Active Roles Count
        long totalRoles = roleRepository.count();
        model.addAttribute("roleCount", totalRoles);

        return "dashboard";
    }
}