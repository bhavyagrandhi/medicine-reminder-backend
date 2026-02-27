package com.medicine.reminder.dto;

public class UserDTO {

    private Long id;
    private String name;
    private String email;
    private int age;
    private String password;  // 🔥 YOU WERE MISSING THIS

    public UserDTO() {}

    public UserDTO(Long id, String name, String email, int age, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.password = password;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public String getPassword() { return password; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(int age) { this.age = age; }
    public void setPassword(String password) { this.password = password; }
}