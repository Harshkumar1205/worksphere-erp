package com.worksphere.worksphere_erp.controller;

import com.worksphere.worksphere_erp.entity.Asset;
import com.worksphere.worksphere_erp.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping
    public String listAssets(Model model) {
        model.addAttribute("assets", assetService.getAllAssets());
        model.addAttribute("totalAssets", assetService.getTotalAssetsCount());
        model.addAttribute("assignedAssets", assetService.getAssignedAssetsCount());
        model.addAttribute("inStockAssets", assetService.getInStockAssetsCount());
        model.addAttribute("newAsset", new Asset());
        return "assets";
    }

    @PostMapping("/save")
    public String saveAsset(@ModelAttribute("newAsset") Asset asset) {
        assetService.saveAsset(asset);
        return "redirect:/assets";
    }

    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id) {
        assetService.deleteAsset(id);
        return "redirect:/assets";
    }
}