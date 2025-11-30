package com.enterprise.customermvc.controller;

import com.enterprise.customermvc.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class DashboardController {
    
    private final DashboardService dashboardService;
    
    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("stats", dashboardService.getDashboardStats());
        model.addAttribute("topPurchases", dashboardService.getTopPurchases(10));
        model.addAttribute("topProducts", dashboardService.getTopBlackFridayProducts());
        model.addAttribute("blackFridaySales", dashboardService.getAllBlackFridaySales());
        model.addAttribute("blackFridayOffers", dashboardService.getAllBlackFridayOffers());
        return "dashboard";
    }
    
    @GetMapping("/api/stats")
    public org.springframework.http.ResponseEntity<?> getStats() {
        return org.springframework.http.ResponseEntity.ok(dashboardService.getDashboardStats());
    }
}

