package app.comparator;

import app.model.Student;
import java.util.Comparator;

public final class StudentComparator {

    private StudentComparator() {
        throw new AssertionError("Не для создания экземпляров");
    }

    public static Comparator<Student> byGroupNumber() {
        return Comparator.comparing(Student::getGroupNumber);
    }

    public static Comparator<Student> byAverageGrade() {
        return Comparator.comparing(Student::getAverageGrade);
    }

    public static Comparator<Student> byRecordBookNumber() {
        return Comparator.comparing(Student::getRecordBook);
    }

    public static Comparator<Student> naturalOrder(){
        return byGroupNumber()
                .thenComparing(byAverageGrade())
                .thenComparing(byRecordBookNumber());
    }
}