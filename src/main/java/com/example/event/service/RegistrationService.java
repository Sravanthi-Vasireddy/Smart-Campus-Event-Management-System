package com.example.event.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.event.model.Registration;
import com.example.event.repository.RegistrationRepository;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository repo;

    public Registration save(Registration r) {
        return repo.save(r);
    }

    public List<Registration> getAll() {
        return repo.findAll();
    }
    public void deleteById(int id) {
        repo.deleteById(id);
    }
}