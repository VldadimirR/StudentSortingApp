package app.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void shouldCreateStudentWithValidData() {
        Student student = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertEquals(101, student.getGroupNumber());
        assertEquals(4.5, student.getAverageGrade());
        assertEquals("0012", student.getRecordBook());
    }

    @Test
    void shouldThrowExceptionForInvalidGroupNumber() {

        Student.Builder builder = Student.builder()
                .groupNumber(0)
                .averageGrade(4.5)
                .recordBook("0012");

        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void shouldThrowExceptionForNegativeAverageGrade() {

        Student.Builder builder = Student.builder()
                .groupNumber(101)
                .averageGrade(-1)
                .recordBook("0012");

        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void shouldThrowExceptionForAverageGradeAboveFive() {
        Student.Builder builder = Student.builder()
                .groupNumber(101)
                .averageGrade(6)
                .recordBook("0012");
        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void shouldThrowExceptionForInvalidRecordBook() {

        Student.Builder builder = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("123");
        assertThrows(IllegalArgumentException.class, builder::build);
    }

    @Test
    void shouldReturnTrueWhenStudentsHaveSameData() {
        Student first = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        Student second = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertEquals(first, second);
    }

    @Test
    void shouldReturnFalseWhenStudentsHaveDifferentData() {
        Student first = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        Student second = Student.builder()
                .groupNumber(102)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertNotEquals(first, second);
    }

    @Test
    void shouldReturnTrueWhenComparingStudentWithItself() {
        Student student = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertEquals(student, student);
    }

    @Test
    void shouldReturnSameHashCodeForEqualStudents() {
        Student first = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        Student second = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldReturnConsistentHashCode() {
        Student student = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        int firstHash = student.hashCode();
        int secondHash = student.hashCode();

        assertEquals(firstHash, secondHash);
    }


    @Test
    void shouldReturnCorrectStringRepresentation() {
        Student student = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertEquals("101;4.5;0012", student.toString());
    }



}
