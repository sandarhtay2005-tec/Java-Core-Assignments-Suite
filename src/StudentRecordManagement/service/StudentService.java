package StudentRecordManagement.service;

import StudentRecordManagement.exception.InvalidDataException;
import StudentRecordManagement.exception.StudentNotFoundException;
import StudentRecordManagement.model.Grade;
import StudentRecordManagement.model.Student;

import java.util.*;
import java.util.stream.Collectors;

public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void setStudents(List<Student> loaded) {
        students.clear();
        students.addAll(loaded);
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public void addStudent(Student student) throws InvalidDataException {
        if (student.getMark() < 0 || student.getMark() > 100 || student.getAge() <= 0) {
            throw new InvalidDataException("Age must be > 0 and mark must be between 0 and 100.");
        }
        boolean exists = students.stream().anyMatch(s -> s.getId() == student.getId());
        if (exists) {
            throw new InvalidDataException("Duplicate student ID: " + student.getId());
        }
        students.add(student);
    }

    public void removeStudentById(int id) throws StudentNotFoundException {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (!removed) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }
    }

    public Student searchById(int id) throws StudentNotFoundException {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
    }

    public void printStreamReports() {
        if (students.isEmpty()) {
            System.out.println("No student records to generate reports.");
            return;
        }

        System.out.println("\n--- Stream API Reports ---");

        // Filter marks >= 80
        List<Student> topGroup = students.stream()
                .filter(s -> s.getMark() >= 80)
                .collect(Collectors.toList());
        System.out.println("Students with marks >= 80: " + topGroup.size());
        topGroup.forEach(s -> System.out.println("  " + s));

        // Sort descending by marks
        System.out.println("\nSorted by Marks (Descending):");
        students.stream()
                .sorted(Comparator.comparingInt(Student::getMark).reversed())
                .forEach(s -> System.out.println("  " + s));

        // Top highest mark
        students.stream()
                .max(Comparator.comparingInt(Student::getMark))
                .ifPresent(top -> System.out.println("\nTop Highest Mark: " + top.getName() + " (" + top.getMark() + ")"));

        // Average mark
        double avg = students.stream()
                .mapToInt(Student::getMark)
                .average()
                .orElse(0.0);
        System.out.printf(Locale.US, "Average Mark: %.2f%n", avg);

        // Group by Grade & count per grade
        Map<Grade, Long> countByGrade = students.stream()
                .collect(Collectors.groupingBy(Student::getGrade, Collectors.counting()));
        System.out.println("\nStudent Count per Grade:");
        for (Grade g : Grade.values()) {
            System.out.println("  Grade " + g + ": " + countByGrade.getOrDefault(g, 0L));
        }
    }
}