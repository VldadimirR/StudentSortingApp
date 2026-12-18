package app.comparator;

import app.model.Student;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentComparatorTest {

    @Test
    void shouldSortStudentsByGroupNumber() {
        Student first = Student.builder()
                .groupNumber(103)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        Student second = Student.builder()
                .groupNumber(101)
                .averageGrade(4.0)
                .recordBook("0013")
                .build();

        Student third = Student.builder()
                .groupNumber(102)
                .averageGrade(3.5)
                .recordBook("0014")
                .build();

        List<Student> students = new ArrayList<>(
                List.of(first, second, third)
        );

        students.sort(StudentComparator.byGroupNumber());

        assertEquals(101, students.get(0).getGroupNumber());
        assertEquals(102, students.get(1).getGroupNumber());
        assertEquals(103, students.get(2).getGroupNumber());
    }

    @Test
    void shouldSortStudentsByAverageGrade() {
        Student first = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        Student second = Student.builder()
                .groupNumber(102)
                .averageGrade(2.5)
                .recordBook("0013")
                .build();

        Student third = Student.builder()
                .groupNumber(103)
                .averageGrade(3.5)
                .recordBook("0014")
                .build();

        List<Student> students = new ArrayList<>(
                List.of(first, second, third)
        );

        students.sort(StudentComparator.byAverageGrade());

        assertEquals(2.5, students.get(0).getAverageGrade());
        assertEquals(3.5, students.get(1).getAverageGrade());
        assertEquals(4.5, students.get(2).getAverageGrade());
    }

    @Test
    void shouldSortStudentsByRecordBookNumber() {
        Student first = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0030")
                .build();

        Student second = Student.builder()
                .groupNumber(102)
                .averageGrade(3.5)
                .recordBook("0010")
                .build();

        Student third = Student.builder()
                .groupNumber(103)
                .averageGrade(4.0)
                .recordBook("0020")
                .build();

        List<Student> students = new ArrayList<>(
                List.of(first, second, third)
        );

        students.sort(StudentComparator.byRecordBookNumber());

        assertEquals("0010", students.get(0).getRecordBook());
        assertEquals("0020", students.get(1).getRecordBook());
        assertEquals("0030", students.get(2).getRecordBook());
    }

    @Test
    void shouldSortStudentsByNaturalOrder() {
        Student first = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0030")
                .build();

        Student second = Student.builder()
                .groupNumber(101)
                .averageGrade(3.5)
                .recordBook("0020")
                .build();

        Student third = Student.builder()
                .groupNumber(102)
                .averageGrade(4.0)
                .recordBook("0010")
                .build();

        Student fourth = Student.builder()
                .groupNumber(101)
                .averageGrade(3.5)
                .recordBook("0010")
                .build();

        List<Student> students = new ArrayList<>(
                List.of(first, second, third, fourth)
        );

        students.sort(StudentComparator.naturalOrder());

        assertEquals("0010", students.get(0).getRecordBook());
        assertEquals("0020", students.get(1).getRecordBook());
        assertEquals("0030", students.get(2).getRecordBook());
        assertEquals(102, students.get(3).getGroupNumber());
    }

}
