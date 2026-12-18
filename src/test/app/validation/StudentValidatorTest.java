package app.validation;

import app.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentValidatorTest {

    @Test
    void shouldAcceptValidStudentData() {
        assertDoesNotThrow(() ->
                StudentValidator.validate(101, 4.5, "0012")
        );
    }

    @Test
    void shouldRejectGroupNumberBelowOne() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(0, 4.5, "0012"));
    }

    @Test
    void shouldRejectGroupNumberAbove9999() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(10000, 4.5, "0012"));
    }

    @Test
    void shouldRejectAverageGradeBelowTwo() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(101, 1.9, "0012"));
    }

    @Test
    void shouldRejectAverageGradeAboveFive() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(101, 5.1, "0012"));
    }

    @Test
    void shouldAcceptAverageGradeAtBoundaries() {
        assertDoesNotThrow(() ->
                StudentValidator.validate(101, 2.0, "0012"));

        assertDoesNotThrow(() ->
                StudentValidator.validate(101, 5.0, "0012"));
    }

    @Test
    void shouldRejectRecordBookWithThreeDigits() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(101, 4.5, "123"));
    }

    @Test
    void shouldRejectRecordBookWithFiveDigits() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(101, 4.5, "12345"));
    }

    @Test
    void shouldRejectRecordBookWithLetters() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(101, 4.5, "12A4"));
    }

    @Test
    void shouldRejectNullRecordBook() {
        assertThrows(IllegalArgumentException.class,
                () -> StudentValidator.validate(101, 4.5, null));
    }

    @Test
    void shouldAcceptValidStudentObject() {
        Student student = Student.builder()
                .groupNumber(101)
                .averageGrade(4.5)
                .recordBook("0012")
                .build();

        assertDoesNotThrow(() -> StudentValidator.validate(student));
    }

    @Test
    void shouldRejectNullStudent() {
        assertThrows(NullPointerException.class,
                () -> StudentValidator.validate(null));
    }
}