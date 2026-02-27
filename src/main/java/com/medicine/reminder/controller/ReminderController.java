package com.medicine.reminder.controller;

import com.medicine.reminder.model.ReminderLog;
import com.medicine.reminder.repository.ReminderLogRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reminders")
@CrossOrigin
public class ReminderController {

    private final ReminderLogRepository reminderLogRepository;

    public ReminderController(ReminderLogRepository reminderLogRepository) {
        this.reminderLogRepository = reminderLogRepository;
    }

    @GetMapping("/my")
    public List<ReminderLog> getMyReminders() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return reminderLogRepository.findByUserEmail(email);
    }

    @GetMapping("/admin/all")
    public List<ReminderLog> getAllReminders() {
        return reminderLogRepository.findAll();
    }
}