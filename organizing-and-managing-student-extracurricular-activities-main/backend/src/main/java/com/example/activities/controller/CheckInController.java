package com.example.activities.controller;

import com.example.activities.model.CheckIn;
import com.example.activities.service.CheckInService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/check-ins")
@RequiredArgsConstructor
public class CheckInController {

    private final CheckInService service;

    @GetMapping
    public List<CheckIn> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CheckIn> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<CheckIn> create(@RequestBody CheckIn entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CheckIn> update(@PathVariable String id, @RequestBody CheckIn entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}