package com.worksphere.worksphere_erp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "assets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "asset_tag", nullable = false, unique = true)
    private String assetTag;

    @Column(nullable = false)
    private String name;

    private String category; // Laptop, Monitor, Keyboard, etc.

    @Column(nullable = false)
    private String status; // Allocated, In Stock, Repair

    private String assignedTo; // Employee Name

    @PrePersist
    public void generateAssetTag() {
        if (this.assetTag == null || this.assetTag.trim().isEmpty()) {
            this.assetTag = "AST-" + (System.currentTimeMillis() % 10000);
        }
    }
}