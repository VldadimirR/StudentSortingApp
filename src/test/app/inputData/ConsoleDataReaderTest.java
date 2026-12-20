package app.inputData;

import app.model.Student;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class ConsoleDataReaderTest {

    @Test
    void shouldReturnArrayWithRequestedLength() {
        String input = """
            101
            4.5
            0012
            102
            3.8
            0013
            103
            4.2
            0014
            """;

        Scanner scanner = new Scanner(input);
        ConsoleDataReader reader = new ConsoleDataReader(scanner);

        Student[] students = reader.read(3);

        assertEquals(3, students.length);
    }

    @Test
    void shouldReturnArrayWithValidStudents() {
        String input = """
            101
            4.5
            0012
            102
            3.8
            0013
            103
            4.2
            0014
            """;

        Scanner scanner = new Scanner(input);
        ConsoleDataReader reader = new ConsoleDataReader(scanner);

        Student[] students = reader.read(3);

        assertNotNull(students);
        assertNotNull(students[0]);
        assertNotNull(students[1]);
        assertNotNull(students[2]);
    }

    @Test
    void shouldReturnEmptyArrayWhenLengthIsZero() {
        Scanner scanner = new Scanner("");
        ConsoleDataReader reader = new ConsoleDataReader(scanner);

        Student[] students = reader.read(0);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

    @Test
    void shouldThrowExceptionWhenLengthIsNegative() {
        Scanner scanner = new Scanner("");
        ConsoleDataReader reader = new ConsoleDataReader(scanner);

        assertThrows(
                NegativeArraySizeException.class,
                () -> reader.read(-1)
        );
    }

    @Test
    void shouldAskAgainWhenGroupNumberIsInvalid() {
        String input = """
            0
            4.5
            0012
            101
            4.5
            0012
            """;

        Student[] students = readStudents(input, 1);

        assertNotNull(students[0]);
        assertEquals(101, students[0].getGroupNumber());
    }

    @Test
    void shouldAskAgainWhenAverageGradeIsInvalid() {
        String input = """
            101
            6.0
            0012
            102
            4.5
            0013
            """;

        Student[] students = readStudents(input, 1);

        assertStudent(students[0], 102, 4.5, "0013");

    }

    @Test
    void shouldAskAgainWhenRecordBookIsInvalid() {
        String input = """
            101
            4.5
            123
            102
            3.8
            0013
            """;

        Student[] students = readStudents(input, 1);

        assertStudent(students[0], 102, 3.8, "0013");
    }

    @Test
    void shouldAskAgainWhenGroupNumberIsNotANumber() {
        String input = """
            abc
            102
            3.8
            0013
            """;

        Student[] students = readStudents(input, 1);

        assertStudent(students[0], 102, 3.8, "0013");

    }

    @Test
    void shouldAskAgainWhenAverageGradeIsNotANumber() {
        String input = """
            102
            abc
            4.5
            0013
            """;

        Student[] students = readStudents(input, 1);
        assertStudent(students[0], 102, 4.5, "0013");

    }

    @Test
    void shouldAskAgainWhenRecordBookIsEmpty() {
        String input = """
            102
            4.5

            0013
            """;

        Student[] students = readStudents(input, 1);

        assertStudent(students[0], 102, 4.5, "0013");

    }

    @Test
    void shouldReadMultipleStudents() {
        String input = """
            101
            4.5
            0012
            102
            3.8
            0013
            """;

        Student[] students = readStudents(input, 2);

        assertEquals(2, students.length);

        assertStudent(students[0], 101, 4.5, "0012");
        assertStudent(students[1], 102, 3.8, "0013");
    }

    @Test
    void shouldAskAgainWhenGroupNumberIsEmpty() {
        String input = """

            102
            4.5
            0013
            """;

        Student[] students = readStudents(input, 1);

        assertStudent(students[0], 102, 4.5, "0013");
    }

    @Test
    void shouldAskAgainWhenAverageGradeIsEmpty() {
        String input = """
            102

            4.5
            0013
            """;

        Student[] students = readStudents(input, 1);

        assertStudent(students[0], 102, 4.5, "0013");
    }

    private Student[] readStudents(String input, int length) {
        Scanner scanner = new Scanner(input);
        ConsoleDataReader reader = new ConsoleDataReader(scanner);
        return reader.read(length);
    }

    private void assertStudent(
            Student student,
            int groupNumber,
            double averageGrade,
            String recordBook
    ) {
        assertNotNull(student);
        assertEquals(groupNumber, student.getGroupNumber());
        assertEquals(averageGrade, student.getAverageGrade());
        assertEquals(recordBook, student.getRecordBook());
    }


}
