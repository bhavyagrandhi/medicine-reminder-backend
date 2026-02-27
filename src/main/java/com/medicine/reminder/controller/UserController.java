package com.medicine.reminder.controller;

import com.medicine.reminder.dto.UserDTO;
import com.medicine.reminder.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 👑 ADMIN: Get All Users
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    // 👑 ADMIN: User Count
    @GetMapping("/count")
    @PreAuthorize("hasRole('ADMIN')")
    public long getUserCount() {
        return userService.getUserCount();
    }
}