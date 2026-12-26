package StudentRecordManagement.model;

public enum Grade {
    A, B, C, D, F;

    public static Grade fromMark(int mark) {
        if (mark >= 80) return A;
        if (mark >= 70) return B;
        if (mark >= 60) return C;
        if (mark >= 50) return D;
        return F;
    }
}
