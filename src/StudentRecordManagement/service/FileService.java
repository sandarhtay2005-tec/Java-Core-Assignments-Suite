package StudentRecordManagement.service;

import StudentRecordManagement.exception.InvalidDataException;
import StudentRecordManagement.model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    private static final String DELIMITER = ";";
    private final String filePath;

    public FileService(String filePath) {
        this.filePath = filePath;
    }

    public List<Student> loadStudents() throws FileNotFoundException, InvalidDataException {
        List<Student> loaded = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("File not found: " + filePath);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("id" + DELIMITER)) {
                    continue; // skip empty or header line
                }

                String[] parts = line.split(DELIMITER, -1);
                if (parts.length != 4) {
                    throw new InvalidDataException("Invalid format at line " + lineNumber + ": " + line);
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    int mark = Integer.parseInt(parts[3].trim());

                    if (name.isEmpty() || age <= 0 || mark < 0 || mark > 100) {
                        throw new InvalidDataException("Out-of-range data at line " + lineNumber);
                    }
                    loaded.add(new Student(id, name, age, mark));
                } catch (NumberFormatException e) {
                    throw new InvalidDataException("Number format error at line " + lineNumber + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new InvalidDataException("I/O error reading file: " + e.getMessage());
        }
        return loaded;
    }

    public void saveStudents(List<Student> students) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println(String.join(DELIMITER, "id", "name", "age", "marks"));
            for (Student s : students) {
                String[] parts = {
                        String.valueOf(s.getId()),
                        s.getName(),
                        String.valueOf(s.getAge()),
                        String.valueOf(s.getMark())
                };
                pw.println(String.join(DELIMITER, parts));
            }
        }
    }
}