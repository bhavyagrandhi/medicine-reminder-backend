package com.medicine.reminder.service;

import com.medicine.reminder.model.Medicine;
import com.medicine.reminder.model.ReminderLog;
import com.medicine.reminder.repository.MedicineRepository;
import com.medicine.reminder.repository.ReminderLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ReminderService {

    private final MedicineRepository medicineRepository;
    private final ReminderLogRepository reminderLogRepository;

    public ReminderService(MedicineRepository medicineRepository,
                           ReminderLogRepository reminderLogRepository) {
        this.medicineRepository = medicineRepository;
        this.reminderLogRepository = reminderLogRepository;
    }

    public void checkAndSendReminders() {

        LocalTime now = LocalTime.now().withSecond(0).withNano(0);

        List<Medicine> medicines = medicineRepository.findAll();

        for (Medicine medicine : medicines) {

            if (medicine.getReminderTime() == null) continue;

            if (medicine.getReminderTime().equals(now)) {

                if (medicine.getStock() > 0) {

                    medicine.setStock(
                            Math.max(0,
                                    medicine.getStock()
                                            - medicine.getDailyDose())
                    );

                    medicineRepository.save(medicine);

                    reminderLogRepository.save(
                            new ReminderLog(
                                    medicine.getName(),
                                    medicine.getUser().getEmail(),
                                    LocalDateTime.now(),
                                    "SENT"
                            )
                    );

                } else {

                    reminderLogRepository.save(
                            new ReminderLog(
                                    medicine.getName(),
                                    medicine.getUser().getEmail(),
                                    LocalDateTime.now(),
                                    "OUT_OF_STOCK"
                            )
                    );
                }
            }
        }
    }
}