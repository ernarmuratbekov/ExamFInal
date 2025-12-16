package com.example.lms;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    Course create(Course course);

    Optional<Course> findById(String id);

    List<Course> findAll();

    Course update(Course course);

    boolean delete(String id);

    default void close() {
        // optional cleanup hook
    }
}
