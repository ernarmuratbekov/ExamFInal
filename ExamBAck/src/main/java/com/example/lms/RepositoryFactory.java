package com.example.lms;

import java.util.Locale;
import java.util.Map;

public class RepositoryFactory {
    private final Map<String, String> env;

    public RepositoryFactory(Map<String, String> env) {
        this.env = env;
    }

    public CourseRepository create(String type) {
        String normalized = type == null ? "" : type.toLowerCase(Locale.ROOT);
        return switch (normalized) {
            case "postgres", "pg" -> new PostgresCourseRepository(
                    env.getOrDefault("POSTGRES_URL", "jdbc:postgresql://localhost:5432/lms"),
                    env.getOrDefault("POSTGRES_USER", "postgres"),
                    env.getOrDefault("POSTGRES_PASSWORD", "postgres")
            );
            case "mongo", "mongodb" -> new MongoCourseRepository(
                    env.getOrDefault("MONGO_URI", "mongodb://localhost:27017"),
                    env.getOrDefault("MONGO_DB", "lms")
            );
            case "memory", "inmemory", "local" -> new InMemoryCourseRepository();
            default -> throw new IllegalArgumentException("Unknown repository type: " + type);
        };
    }

    public String defaultType() {
        return env.getOrDefault("REPO_TYPE", "memory");
    }
}
