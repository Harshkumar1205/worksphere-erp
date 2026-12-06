package com.worksphere.worksphere_erp.repository;

import com.worksphere.worksphere_erp.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {
    long countByStatus(String status);
}