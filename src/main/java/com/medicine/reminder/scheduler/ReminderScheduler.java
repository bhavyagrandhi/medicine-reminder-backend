package com.medicine.reminder.scheduler;

import com.medicine.reminder.service.ReminderService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReminderScheduler {

    private final ReminderService reminderService;

    public ReminderScheduler(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @Scheduled(cron = "0 * * * * ?")
    public void runReminderTask() {

        System.out.println("🔥 Scheduler running at: " + java.time.LocalTime.now());

        reminderService.checkAndSendReminders();
    }
}