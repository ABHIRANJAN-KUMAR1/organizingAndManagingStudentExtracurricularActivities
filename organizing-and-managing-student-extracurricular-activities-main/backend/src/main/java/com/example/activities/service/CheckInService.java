package com.example.activities.service;

import com.example.activities.model.CheckIn;
import com.example.activities.repository.CheckInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CheckInService {

    private final CheckInRepository repository;

    public List<CheckIn> findAll() {
        return repository.findAll();
    }

    public CheckIn findById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("CheckIn not found"));
    }

    public CheckIn save(CheckIn entity) {
        return repository.save(entity);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}