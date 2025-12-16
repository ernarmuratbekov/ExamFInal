package com.example.lms;

import java.util.Objects;
import java.util.UUID;

public class Course {
    private String id;
    private String title;
    private String description;
    private String instructor;
    private int durationHours;

    public Course(String id, String title, String description, String instructor, int durationHours) {
        this.id = id == null || id.isBlank() ? UUID.randomUUID().toString() : id;
        this.title = title;
        this.description = description;
        this.instructor = instructor;
        this.durationHours = durationHours;
    }

    public static Course withNewId(Course source) {
        return new Course(UUID.randomUUID().toString(), source.title, source.description, source.instructor, source.durationHours);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(int durationHours) {
        this.durationHours = durationHours;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", instructor='" + instructor + '\'' +
                ", durationHours=" + durationHours +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(id, course.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
