package StudentManagement;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final Map<String, Integer> subjectMarks;

    public Student(String id, String name, Map<String, Integer> subjectMarks) {
        this.id = id;
        this.name = name;
        this.subjectMarks = new LinkedHashMap<>(subjectMarks);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getSubjectMarks() {
        return subjectMarks;
    }

    public int getTotalMarks() {
        return subjectMarks.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public double getAverageMarks() {
        return subjectMarks.values().stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student ID: ").append(id).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Subjects:\n");
        subjectMarks.forEach((subject, mark) ->
                sb.append("  ").append(subject).append(": ").append(mark).append("\n"));
        sb.append("Total Marks: ").append(getTotalMarks()).append("\n");
        sb.append(String.format(Locale.US, "Average: %.2f", getAverageMarks()));
        return sb.toString();
    }
}