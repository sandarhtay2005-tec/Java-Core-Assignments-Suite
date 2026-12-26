package StudentRecordManagement.model;

public class Student extends Person {
    private static final String DELIMITER = ";";

    private final int id;
    private int mark;
    private Grade grade;

    public Student(int id, String name, int age, int mark) {
        super(name, age);
        this.id = id;
        this.mark = mark;
        this.grade = Grade.fromMark(mark);
    }

    public int getId() { return id; }
    public int getMark() { return mark; }
    public Grade getGrade() { return grade; }

    public void setMark(int mark) {
        this.mark = mark;
        this.grade = Grade.fromMark(mark);
    }

    @Override
    public String describe() {
        return String.format("ID: %d | %s | Mark: %d | Grade: %s",
                id, super.describe(), mark, grade);
    }

    public String toDelimited(String delimiter) {
        return String.join(delimiter,
                String.valueOf(id),
                getName(),
                String.valueOf(getAge()),
                String.valueOf(mark));
    }

    public String toSemicolonSeparated() {
        return toDelimited(DELIMITER);
    }

    public String toCsv() {
        return toSemicolonSeparated();
    }

    @Override
    public String toString() {
        return describe();
    }
}