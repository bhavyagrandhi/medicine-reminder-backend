package com.medicine.reminder.model;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int stock;

    @Column(name = "reminder_time")
    private LocalTime reminderTime;  

    private int dailyDose;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Medicine() {}

    public Medicine(Long id, String name, int stock,
                    LocalTime reminderTime, int dailyDose, User user) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.reminderTime = reminderTime;
        this.dailyDose = dailyDose;
        this.user = user;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }
    public LocalTime getReminderTime() { return reminderTime; }
    public int getDailyDose() { return dailyDose; }
    public User getUser() { return user; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setStock(int stock) { this.stock = stock; }
    public void setReminderTime(LocalTime reminderTime) { this.reminderTime = reminderTime; }
    public void setDailyDose(int dailyDose) { this.dailyDose = dailyDose; }
    public void setUser(User user) { this.user = user; }
}