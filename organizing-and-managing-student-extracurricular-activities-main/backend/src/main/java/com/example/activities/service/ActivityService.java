package com.example.activities.service;

import com.example.activities.model.Activity;
import com.example.activities.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository repository;

    public List<Activity> findAll() {
        return repository.findAll();
    }

    public Activity findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Activity not found: " + id));
    }

    @SuppressWarnings("null")
    public Activity save(Activity entity) {
        return repository.save(entity);
    }

    public Activity update(String id, Activity incoming) {
        Activity existing = findById(id);

        if (incoming.getTitle() != null)            existing.setTitle(incoming.getTitle());
        if (incoming.getDescription() != null)      existing.setDescription(incoming.getDescription());
        if (incoming.getCategory() != null)         existing.setCategory(incoming.getCategory());
        if (incoming.getDate() != null)             existing.setDate(incoming.getDate());
        if (incoming.getStartTime() != null)        existing.setStartTime(incoming.getStartTime());
        if (incoming.getEndTime() != null)          existing.setEndTime(incoming.getEndTime());
        if (incoming.getVenue() != null)            existing.setVenue(incoming.getVenue());
        if (incoming.getMaxParticipants() != null)  existing.setMaxParticipants(incoming.getMaxParticipants());
        if (incoming.getCurrentParticipants() != null) existing.setCurrentParticipants(incoming.getCurrentParticipants());
        if (incoming.getWaitlist() != null)         existing.setWaitlist(incoming.getWaitlist());
        if (incoming.getTags() != null)             existing.setTags(incoming.getTags());

        return repository.save(existing);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}