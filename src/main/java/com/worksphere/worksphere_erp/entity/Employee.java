package com.worksphere.worksphere_erp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_code", nullable = false, unique = true)
    private String employeeCode;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private String department;

    private String designation;

    private Double salary;

    // Hibernate save se pehle auto-generate karega employeeCode agar missing hoga
    @PrePersist
    public void generateEmployeeCode() {
        if (this.employeeCode == null || this.employeeCode.trim().isEmpty()) {
            this.employeeCode = "EMP-" + (System.currentTimeMillis() % 100000);
        }
    }
}