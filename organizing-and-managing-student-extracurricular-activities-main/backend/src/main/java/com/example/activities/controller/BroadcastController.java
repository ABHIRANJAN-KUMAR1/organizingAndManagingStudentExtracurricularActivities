package com.example.activities.controller;

import com.example.activities.model.Broadcast;
import com.example.activities.service.BroadcastService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/broadcasts")
@RequiredArgsConstructor
public class BroadcastController {

    private final BroadcastService service;

    @GetMapping
    public List<Broadcast> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Broadcast> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Broadcast> create(@RequestBody Broadcast entity) {
        return ResponseEntity.ok(service.save(entity));
    }

@PutMapping("/{id}")
    public ResponseEntity<Broadcast> update(@PathVariable String id, @RequestBody Broadcast entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}