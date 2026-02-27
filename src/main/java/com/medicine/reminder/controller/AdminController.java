package com.medicine.reminder.controller;

import com.medicine.reminder.dto.AdminAnalyticsDTO;
import com.medicine.reminder.service.AdminService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/analytics")
    @PreAuthorize("hasRole('ADMIN')")
    public AdminAnalyticsDTO getAnalytics() {
        return adminService.getAnalytics();
    }
}