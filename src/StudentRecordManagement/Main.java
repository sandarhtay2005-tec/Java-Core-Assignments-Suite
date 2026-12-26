package StudentRecordManagement;


import StudentRecordManagement.exception.InvalidDataException;
import StudentRecordManagement.exception.StudentNotFoundException;
import StudentRecordManagement.model.Student;
import StudentRecordManagement.service.FileService;
import StudentRecordManagement.service.StudentService;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        FileService fileService = new FileService(FILE_NAME);
        StudentService studentService = new StudentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Record Management System ===");
            System.out.println("1. Load students from file");
            System.out.println("2. Add new student");
            System.out.println("3. Remove student");
            System.out.println("4. Search student");
            System.out.println("5. Show all students");
            System.out.println("6. Stream Reports (Top highest mark, average mark, student count per grade)");
            System.out.println("7. Save to file");
            System.out.println("0. Exit");
            System.out.print("Select: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        studentService.setStudents(fileService.loadStudents());
                        System.out.println("Loaded " + studentService.getStudents().size() + " students.");
                    }
                    case "2" -> {
                        int id = readInt(scanner, "Enter ID: ");
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine().trim();
                        int age = readInt(scanner, "Enter Age: ");
                        int mark = readInt(scanner, "Enter Mark (0-100): ");
                        studentService.addStudent(new Student(id, name, age, mark));
                        System.out.println("Student added.");
                    }
                    case "3" -> {
                        int id = readInt(scanner, "Enter ID to remove: ");
                        studentService.removeStudentById(id);
                        System.out.println("Student removed.");
                    }
                    case "4" -> {
                        int id = readInt(scanner, "Enter ID to search: ");
                        Student found = studentService.searchById(id);
                        System.out.println(found);
                    }
                    case "5" -> {
                        if (studentService.getStudents().isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            studentService.getStudents().forEach(System.out::println);
                        }
                    }
                    case "6" -> studentService.printStreamReports();
                    case "7" -> {
                        fileService.saveStudents(studentService.getStudents());
                        System.out.println("Saved to " + FILE_NAME);
                    }
                    case "0" -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (FileNotFoundException e) {
                System.out.println("File Error: " + e.getMessage());
            } catch (InvalidDataException | StudentNotFoundException e) {
                System.out.println("Validation/Lookup Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Save Error: " + e.getMessage());
            }
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}