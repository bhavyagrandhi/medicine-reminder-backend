package com.medicine.reminder.dto;

public class AdminAnalyticsDTO {

    private long totalUsers;
    private long totalMedicines;
    private long totalRemindersSent;
    private long totalOutOfStock;
    private long todayReminders;

    public AdminAnalyticsDTO(long totalUsers,
                             long totalMedicines,
                             long totalRemindersSent,
                             long totalOutOfStock,
                             long todayReminders) {
        this.totalUsers = totalUsers;
        this.totalMedicines = totalMedicines;
        this.totalRemindersSent = totalRemindersSent;
        this.totalOutOfStock = totalOutOfStock;
        this.todayReminders = todayReminders;
    }

    public long getTotalUsers() { return totalUsers; }
    public long getTotalMedicines() { return totalMedicines; }
    public long getTotalRemindersSent() { return totalRemindersSent; }
    public long getTotalOutOfStock() { return totalOutOfStock; }
    public long getTodayReminders() { return todayReminders; }
}