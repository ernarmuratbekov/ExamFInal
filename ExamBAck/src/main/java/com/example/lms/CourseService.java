package com.example.lms;

import java.util.List;
import java.util.Optional;

public class CourseService {
    private CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public void switchRepository(CourseRepository repository) {
        this.repository = repository;
    }

    public Course create(String title, String description, String instructor, int durationHours) {
        validate(title, durationHours);
        return repository.create(new Course(null, title, description, instructor, durationHours));
    }

    public Optional<Course> find(String id) {
        return repository.findById(id);
    }

    public List<Course> list() {
        return repository.findAll();
    }

    public Optional<Course> update(String id, String title, String description, String instructor, int durationHours) {
        validate(title, durationHours);
        return repository.findById(id).map(existing -> {
            existing.setTitle(title);
            existing.setDescription(description);
            existing.setInstructor(instructor);
            existing.setDurationHours(durationHours);
            return repository.update(existing);
        });
    }

    public boolean delete(String id) {
        return repository.delete(id);
    }

    private void validate(String title, int durationHours) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        if (durationHours <= 0) {
            throw new IllegalArgumentException("durationHours must be positive");
        }
    }
}
