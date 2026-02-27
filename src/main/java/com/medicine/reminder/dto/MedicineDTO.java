package com.medicine.reminder.dto;

import java.time.LocalTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MedicineDTO {

    private Long id;

    @NotBlank(message = "Medicine name is required")
    private String name;

    @Min(value = 1, message = "Daily dose must be at least 1")
    private int dailyDose;

    @Min(value = 1, message = "Stock must be at least 1")
    private int stock;

    @NotNull(message = "Reminder time is required")
    private LocalTime reminderTime;

    @NotNull(message = "User ID is required")
    private Long userId;

    public MedicineDTO() {}

    public MedicineDTO(Long id, String name, int dailyDose,
                       int stock, LocalTime reminderTime, Long userId) {
        this.id = id;
        this.name = name;
        this.dailyDose = dailyDose;
        this.stock = stock;
        this.reminderTime = reminderTime;
        this.userId = userId;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getDailyDose() { return dailyDose; }
    public int getStock() { return stock; }
    public LocalTime getReminderTime() { return reminderTime; }
    public Long getUserId() { return userId; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDailyDose(int dailyDose) { this.dailyDose = dailyDose; }
    public void setStock(int stock) { this.stock = stock; }
    public void setReminderTime(LocalTime reminderTime) { this.reminderTime = reminderTime; }
    public void setUserId(Long userId) { this.userId = userId; }
}