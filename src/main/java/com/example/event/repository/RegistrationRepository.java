package com.example.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.event.model.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Integer> {
}