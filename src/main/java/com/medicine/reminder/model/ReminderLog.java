package com.medicine.reminder.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminder_logs")
public class ReminderLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicineName;

    private String userEmail;

    private LocalDateTime triggeredAt;

    private String status; // SENT / OUT_OF_STOCK

    public ReminderLog() {}

    public ReminderLog(String medicineName,
                       String userEmail,
                       LocalDateTime triggeredAt,
                       String status) {
        this.medicineName = medicineName;
        this.userEmail = userEmail;
        this.triggeredAt = triggeredAt;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getMedicineName() { return medicineName; }
    public String getUserEmail() { return userEmail; }
    public LocalDateTime getTriggeredAt() { return triggeredAt; }
    public String getStatus() { return status; }

    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public void setTriggeredAt(LocalDateTime triggeredAt) { this.triggeredAt = triggeredAt; }
    public void setStatus(String status) { this.status = status; }
}