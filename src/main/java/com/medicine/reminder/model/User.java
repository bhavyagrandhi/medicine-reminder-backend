package com.medicine.reminder.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@JsonIgnoreProperties({
        "password",
        "authorities",
        "enabled",
        "accountNonExpired",
        "accountNonLocked",
        "credentialsNonExpired",
        "username"
})
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    private int age;

    private String password;

    private String role; // USER or ADMIN

    public User() {}

    // =====================
    // BASIC GETTERS
    // =====================

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getEmail() { return email; }

    public int getAge() { return age; }

    public String getRole() { return role; }

    // =====================
    // SECURITY METHODS
    // =====================

    @Override
    @JsonIgnore
    public String getPassword() {
        return password;
    }

    @Override
    @JsonIgnore
    public String getUsername() {
        return email;
    }

    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override @JsonIgnore
    public boolean isAccountNonExpired() { return true; }

    @Override @JsonIgnore
    public boolean isAccountNonLocked() { return true; }

    @Override @JsonIgnore
    public boolean isCredentialsNonExpired() { return true; }

    @Override @JsonIgnore
    public boolean isEnabled() { return true; }

    // =====================
    // SETTERS
    // =====================

    public void setId(Long id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setEmail(String email) { this.email = email; }

    public void setAge(int age) { this.age = age; }

    public void setPassword(String password) { this.password = password; }

    public void setRole(String role) { this.role = role; }
}