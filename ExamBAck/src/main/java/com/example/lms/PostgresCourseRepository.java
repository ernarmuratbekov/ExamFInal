package com.example.lms;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PostgresCourseRepository implements CourseRepository {
    private static final Logger log = LoggerFactory.getLogger(PostgresCourseRepository.class);
    private final HikariDataSource dataSource;

    public PostgresCourseRepository(String url, String user, String password) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(user);
        config.setPassword(password);
        config.setMaximumPoolSize(5);
        config.setPoolName("course-pool");
        this.dataSource = new HikariDataSource(config);
        ensureSchema();
    }

    private void ensureSchema() {
        String ddl = "CREATE TABLE IF NOT EXISTS courses (" +
                "id VARCHAR(64) PRIMARY KEY, " +
                "title TEXT NOT NULL, " +
                "description TEXT, " +
                "instructor TEXT, " +
                "duration_hours INTEGER NOT NULL" +
                ")";
        try (Connection conn = dataSource.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(ddl);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to ensure schema", e);
        }
    }

    @Override
    public Course create(Course course) {
        String id = course.getId() == null ? UUID.randomUUID().toString() : course.getId();
        String sql = "INSERT INTO courses (id, title, description, instructor, duration_hours) VALUES (?,?,?,?,?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.setString(2, course.getTitle());
            ps.setString(3, course.getDescription());
            ps.setString(4, course.getInstructor());
            ps.setInt(5, course.getDurationHours());
            ps.executeUpdate();
            return new Course(id, course.getTitle(), course.getDescription(), course.getInstructor(), course.getDurationHours());
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert course", e);
        }
    }

    @Override
    public Optional<Course> findById(String id) {
        String sql = "SELECT id, title, description, instructor, duration_hours FROM courses WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(map(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find course", e);
        }
    }

    @Override
    public List<Course> findAll() {
        String sql = "SELECT id, title, description, instructor, duration_hours FROM courses ORDER BY title";
        List<Course> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to list courses", e);
        }
    }

    @Override
    public Course update(Course course) {
        String sql = "UPDATE courses SET title=?, description=?, instructor=?, duration_hours=? WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getInstructor());
            ps.setInt(4, course.getDurationHours());
            ps.setString(5, course.getId());
            int updated = ps.executeUpdate();
            if (updated == 0) {
                throw new RuntimeException("Course not found: " + course.getId());
            }
            return course;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update course", e);
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM courses WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete course", e);
        }
    }

    private Course map(ResultSet rs) throws SQLException {
        return new Course(
                rs.getString("id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getString("instructor"),
                rs.getInt("duration_hours")
        );
    }

    @Override
    public void close() {
        log.info("Closing Postgres datasource");
        dataSource.close();
    }
}
