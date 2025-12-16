package com.example.lms;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Map<String, String> env = EnvLoader.load();
        RepositoryFactory factory = new RepositoryFactory(env);
        String initialType = factory.defaultType();

        CourseRepository repository = factory.create(initialType);
        CourseService service = new CourseService(repository);

        System.out.println("LMS CLI (repository type: " + initialType + ")");
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1" -> listCourses(service);
                    case "2" -> createCourse(scanner, service);
                    case "3" -> findCourse(scanner, service);
                    case "4" -> updateCourse(scanner, service);
                    case "5" -> deleteCourse(scanner, service);
                    case "6" -> {
                        System.out.print("Enter repository type (postgres | mongo | memory): ");
                        String type = scanner.nextLine().trim();
                        try {
                            repository.close();
                        } catch (Exception ignored) {
                            // no-op
                        }
                        repository = factory.create(type);
                        service.switchRepository(repository);
                        System.out.println("Switched to repository: " + type);
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Unknown option");
                }
            }
        } finally {
            try {
                repository.close();
            } catch (Exception ignored) {
                // ignore
            }
        }
        System.out.println("Bye");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) List courses");
        System.out.println("2) Create course");
        System.out.println("3) Find course");
        System.out.println("4) Update course");
        System.out.println("5) Delete course");
        System.out.println("6) Switch repository");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void listCourses(CourseService service) {
        List<Course> courses = service.list();
        if (courses.isEmpty()) {
            System.out.println("No courses found");
        } else {
            courses.forEach(System.out::println);
        }
    }

    private static void createCourse(Scanner scanner, CourseService service) {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Instructor: ");
        String instructor = scanner.nextLine();
        int duration = readInt(scanner, "Duration hours: ");
        Course created = service.create(title, description, instructor, duration);
        System.out.println("Created: " + created);
    }

    private static void findCourse(Scanner scanner, CourseService service) {
        System.out.print("Course ID: ");
        String id = scanner.nextLine();
        Optional<Course> course = service.find(id);
        course.ifPresentOrElse(System.out::println, () -> System.out.println("Not found"));
    }

    private static void updateCourse(Scanner scanner, CourseService service) {
        System.out.print("Course ID: ");
        String id = scanner.nextLine();
        System.out.print("New title: ");
        String title = scanner.nextLine();
        System.out.print("New description: ");
        String description = scanner.nextLine();
        System.out.print("New instructor: ");
        String instructor = scanner.nextLine();
        int duration = readInt(scanner, "New duration hours: ");
        Optional<Course> updated = service.update(id, title, description, instructor, duration);
        updated.ifPresentOrElse(c -> System.out.println("Updated: " + c), () -> System.out.println("Not found"));
    }

    private static void deleteCourse(Scanner scanner, CourseService service) {
        System.out.print("Course ID: ");
        String id = scanner.nextLine();
        boolean deleted = service.delete(id);
        System.out.println(deleted ? "Deleted" : "Not found");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number");
            }
        }
    }
}
