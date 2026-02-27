package com.medicine.reminder.service;

import com.medicine.reminder.model.Medicine;
import com.medicine.reminder.model.User;
import com.medicine.reminder.repository.MedicineRepository;
import com.medicine.reminder.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;
    private final UserRepository userRepository;

    public MedicineService(MedicineRepository medicineRepository,
                           UserRepository userRepository) {
        this.medicineRepository = medicineRepository;
        this.userRepository = userRepository;
    }

    // 🔥 GET Medicines (Role-based)
    public List<Medicine> getMedicinesForLoggedUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        if (user.getRole().equals("ADMIN")) {
            return medicineRepository.findAll();
        }

        return medicineRepository.findByUserEmail(email);
    }

    // 🔥 Create medicine for logged user
    public Medicine saveMedicine(Medicine medicine) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        medicine.setUser(user);

        return medicineRepository.save(medicine);
    }

    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }
}