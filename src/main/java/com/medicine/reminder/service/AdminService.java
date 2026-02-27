package com.medicine.reminder.service;

import com.medicine.reminder.dto.AdminAnalyticsDTO;
import com.medicine.reminder.repository.MedicineRepository;
import com.medicine.reminder.repository.ReminderLogRepository;
import com.medicine.reminder.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final MedicineRepository medicineRepository;
    private final ReminderLogRepository reminderLogRepository;

    public AdminService(UserRepository userRepository,
                        MedicineRepository medicineRepository,
                        ReminderLogRepository reminderLogRepository) {
        this.userRepository = userRepository;
        this.medicineRepository = medicineRepository;
        this.reminderLogRepository = reminderLogRepository;
    }

    public AdminAnalyticsDTO getAnalytics() {

        long totalUsers = userRepository.count();
        long totalMedicines = medicineRepository.count();
        long totalSent = reminderLogRepository.countByStatus("SENT");
        long totalOutOfStock = reminderLogRepository.countByStatus("OUT_OF_STOCK");

        LocalDateTime startOfDay =
                LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay =
                LocalDate.now().atTime(23, 59, 59);

        long todayReminders =
                reminderLogRepository.countByTriggeredAtBetween(
                        startOfDay, endOfDay
                );

        return new AdminAnalyticsDTO(
                totalUsers,
                totalMedicines,
                totalSent,
                totalOutOfStock,
                todayReminders
        );
    }
}