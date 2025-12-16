package com.example.lms;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCourseRepository implements CourseRepository {
    private final Map<String, Course> store = new ConcurrentHashMap<>();

    @Override
    public Course create(Course course) {
        Course toSave = Course.withNewId(course);
        store.put(toSave.getId(), toSave);
        return toSave;
    }

    @Override
    public Optional<Course> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Course update(Course course) {
        store.put(course.getId(), course);
        return course;
    }

    @Override
    public boolean delete(String id) {
        return store.remove(id) != null;
    }
}
