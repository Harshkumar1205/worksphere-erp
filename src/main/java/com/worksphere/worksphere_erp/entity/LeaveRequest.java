package com.worksphere.worksphere_erp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "leave_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeName;

    private String leaveType; // e.g. Sick Leave, Casual Leave, Earned Leave

    private LocalDate startDate;

    private LocalDate endDate;

    private String reason;

    private String status = "PENDING"; // PENDING, APPROVED, REJECTED
}