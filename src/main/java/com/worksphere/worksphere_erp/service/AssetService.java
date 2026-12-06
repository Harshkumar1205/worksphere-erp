package com.worksphere.worksphere_erp.service;

import com.worksphere.worksphere_erp.entity.Asset;
import com.worksphere.worksphere_erp.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public void saveAsset(Asset asset) {
        if (asset.getAssignedTo() != null && !asset.getAssignedTo().trim().isEmpty()) {
            asset.setStatus("Allocated");
        } else {
            asset.setStatus("In Stock");
        }
        assetRepository.save(asset);
    }

    public long getTotalAssetsCount() {
        return assetRepository.count();
    }

    public long getAssignedAssetsCount() {
        return assetRepository.countByStatus("Allocated");
    }

    public long getInStockAssetsCount() {
        return assetRepository.countByStatus("In Stock");
    }

    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }
}