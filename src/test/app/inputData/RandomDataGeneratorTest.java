package app.inputData;

import app.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RandomDataGeneratorTest {

    @Test
    void shouldGenerateRequestedNumberOfStudents() {
        RandomDataGenerator generator = new RandomDataGenerator();

        Student[] students = generator.read(10);

        assertNotNull(students);
        assertEquals(10, students.length);

        for (Student student : students) {
            assertNotNull(student);
        }
    }

    @Test
    void shouldGenerateGroupNumberWithinValidRange() {
        RandomDataGenerator generator = new RandomDataGenerator();

        Student[] students = generator.read(100);

        for (Student student : students) {
            assertTrue(
                    student.getGroupNumber() >= 1
                            && student.getGroupNumber() <= 9
            );
        }
    }

    @Test
    void shouldGenerateAverageGradeWithinValidRange() {
        RandomDataGenerator generator = new RandomDataGenerator();

        Student[] students = generator.read(100);

        for (Student student : students) {
            assertTrue(
                    student.getAverageGrade() >= 2.0
                            && student.getAverageGrade() <= 5.0
            );
        }
    }

    @Test
    void shouldGenerateRecordBookWithFourDigits() {
        RandomDataGenerator generator = new RandomDataGenerator();

        Student[] students = generator.read(100);

        for (Student student : students) {
            assertTrue(student.getRecordBook().matches("\\d{4}"));
        }
    }

    @Test
    void shouldGenerateDifferentStudentObjects() {
        RandomDataGenerator generator = new RandomDataGenerator();

        Student[] students = generator.read(3);

        assertNotSame(students[0], students[1]);
        assertNotSame(students[1], students[2]);
        assertNotSame(students[0], students[2]);
    }

    @Test
    void shouldReturnEmptyArrayWhenLengthIsZero() {
        RandomDataGenerator generator = new RandomDataGenerator();

        Student[] students = generator.read(0);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

    @Test
    void shouldThrowExceptionWhenLengthIsNegative() {
        RandomDataGenerator generator = new RandomDataGenerator();

        assertThrows(
                NegativeArraySizeException.class,
                () -> generator.read(-1)
        );
    }
}