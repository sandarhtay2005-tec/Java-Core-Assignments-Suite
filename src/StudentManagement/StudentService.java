package StudentManagement;

import java.io.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class StudentService {
    private static final String OBJECT_FILE = "students.bin";
    private static final String DAT_EXPORT_FILE = "students.dat";

    private final List<Student> students = new ArrayList<>();
    private final Set<String> uniqueIds = new HashSet<>();

    public boolean isDuplicateId(String id) {
        return uniqueIds.contains(id.toUpperCase(Locale.ROOT));
    }

    public void addStudent(Student student) {
        students.add(student);
        uniqueIds.add(student.getId().toUpperCase(Locale.ROOT));
    }

    public List<Student> searchStudents(String query) {
        String q = query.toLowerCase(Locale.ROOT);
        return students.stream()
                .filter(s -> s.getId().toLowerCase(Locale.ROOT).contains(q)
                        || s.getName().toLowerCase(Locale.ROOT).contains(q))
                .collect(Collectors.toList());
    }

    public boolean deleteStudent(String id) {
        boolean removed = students.removeIf(s -> s.getId().equalsIgnoreCase(id));
        if (removed) {
            uniqueIds.remove(id.toUpperCase(Locale.ROOT));
        }
        return removed;
    }

    public List<String> calculateResultsAsync() {
        if (students.isEmpty()) {
            return List.of();
        }

        List<CompletableFuture<String>> futures = students.stream()
                .map(s -> CompletableFuture.supplyAsync(() -> {
                    int total = s.getTotalMarks();
                    double avg = s.getAverageMarks();
                    return String.format(Locale.US, "%s (%s) -> Total: %d, Average: %.2f",
                            s.getId(), s.getName(), total, avg);
                }))
                .collect(Collectors.toList());

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        return futures.stream().map(CompletableFuture::join).collect(Collectors.toList());
    }

    public void saveStudentsObject() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(OBJECT_FILE))) {
            oos.writeObject(new ArrayList<>(students));
        }
    }

    @SuppressWarnings("unchecked")
    public int loadStudentsObject() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(OBJECT_FILE))) {
            List<Student> loaded = (List<Student>) ois.readObject();
            students.clear();
            uniqueIds.clear();
            students.addAll(loaded);
            for (Student s : loaded) {
                uniqueIds.add(s.getId().toUpperCase(Locale.ROOT));
            }
            return students.size();
        }
    }

    public void exportDatWithPrintWriter() throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DAT_EXPORT_FILE))) {
            for (Student s : students) {
                pw.println(s);
                pw.println("----------------------------------------");
            }
        }
    }

    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(students);
    }

    public String getObjectFileName() {
        return OBJECT_FILE;
    }

    public String getDatExportFileName() {
        return DAT_EXPORT_FILE;
    }
}