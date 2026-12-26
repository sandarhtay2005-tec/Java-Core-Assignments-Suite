package StudentManagement;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudentManagementApp {
    private final StudentService service = new StudentService();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new StudentManagementApp().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student (Case-insensitive)");
            System.out.println("3. Delete Student");
            System.out.println("4. Calculate Results (Async via CompletableFuture)");
            System.out.println("5. Save Objects (ObjectOutputStream) & Export .dat (PrintWriter)");
            System.out.println("6. Load Objects (ObjectInputStream)");
            System.out.println("7. View All Students");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleAddStudent();
                case "2" -> handleSearchStudent();
                case "3" -> handleDeleteStudent();
                case "4" -> handleCalculateResultsAsync();
                case "5" -> handleSaveAndExport();
                case "6" -> handleLoadObjects();
                case "7" -> handleViewAllStudents();
                case "0" -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void handleAddStudent() {
        System.out.print("Enter Student ID (e.g., S001): ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty() || service.isDuplicateId(id)) {
            System.out.println("Invalid or duplicate Student ID.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        int subjectCount = readIntInRange("How many subjects? ", 1, 20);
        Map<String, Integer> marks = new LinkedHashMap<>();

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Subject " + (i + 1) + " name: ");
            String subject = scanner.nextLine().trim();
            int mark = readIntInRange("Mark for " + subject + " (0-100): ", 0, 100);
            marks.put(subject, mark);
        }

        service.addStudent(new Student(id, name, marks));
        System.out.println("Student added successfully.");
    }

    private void handleSearchStudent() {
        System.out.print("Enter ID or Name to search: ");
        String query = scanner.nextLine().trim();
        List<Student> matches = service.searchStudents(query);

        if (matches.isEmpty()) {
            System.out.println("No matching student found.");
        } else {
            matches.forEach(s -> System.out.println("\n" + s));
        }
    }

    private void handleDeleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine().trim();
        if (service.deleteStudent(id)) {
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student ID not found.");
        }
    }

    private void handleCalculateResultsAsync() {
        List<String> results = service.calculateResultsAsync();
        if (results.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\n--- Async Calculated Results ---");
        results.forEach(System.out::println);
    }

    private void handleSaveAndExport() {
        try {
            service.saveStudentsObject();
            System.out.println("Saved serialized records to " + service.getObjectFileName());
        } catch (IOException e) {
            System.out.println("Failed to save object file: " + e.getMessage());
        }

        try {
            service.exportDatWithPrintWriter();
            System.out.println("Exported formatted records to " + service.getDatExportFileName());
        } catch (IOException e) {
            System.out.println("Failed to export .dat file: " + e.getMessage());
        }
    }

    private void handleLoadObjects() {
        try {
            int count = service.loadStudentsObject();
            System.out.println("Loaded " + count + " students from " + service.getObjectFileName());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load object file: " + e.getMessage());
        }
    }

    private void handleViewAllStudents() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students in list.");
            return;
        }
        students.forEach(s -> System.out.println("\n" + s));
    }

    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Value must be between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
