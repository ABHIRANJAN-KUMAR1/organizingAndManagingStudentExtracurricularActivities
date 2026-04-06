package com.example.activities.service;

import com.example.activities.model.Broadcast;
import com.example.activities.repository.BroadcastRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BroadcastService {

    private final BroadcastRepository repository;

    public List<Broadcast> findAll() {
        return repository.findAll();
    }

    public Broadcast findById(String id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Broadcast not found"));
    }

    public Broadcast save(Broadcast entity) {
        return repository.save(entity);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}