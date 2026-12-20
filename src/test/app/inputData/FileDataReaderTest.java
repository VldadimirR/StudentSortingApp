package app.inputData;

import app.model.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileDataReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldReadStudentsFromFile() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
                                101;4.5;0012
                                102;3.8;0025
                                """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(2);

        assertEquals(2, students.length);

        assertEquals(101, students[0].getGroupNumber());
        assertEquals(4.5, students[0].getAverageGrade());
        assertEquals("0012", students[0].getRecordBook());

        assertEquals(102, students[1].getGroupNumber());
        assertEquals(3.8, students[1].getAverageGrade());
        assertEquals("0025", students[1].getRecordBook());
    }

    @Test
    void shouldReadOnlyRequestedNumberOfStudents() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;4.5;0012
            102;3.8;0025
            103;4.2;0030
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(2);

        assertEquals(2, students.length);
        assertEquals(101, students[0].getGroupNumber());
        assertEquals(102, students[1].getGroupNumber());
    }

    @Test
    void shouldSkipEmptyLines() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;4.5;0012


            102;3.8;0025
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertEquals(2, students.length);
        assertEquals(101, students[0].getGroupNumber());
        assertEquals(102, students[1].getGroupNumber());
    }

    @Test
    void shouldSkipLinesWithInvalidNumberOfFields() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;4.5;0012
            102;3.8
            103;4.2;0030
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertEquals(2, students.length);
        assertEquals(101, students[0].getGroupNumber());
        assertEquals(103, students[1].getGroupNumber());
    }

    @Test
    void shouldSkipLinesWithInvalidGroupNumber() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            abc;4.5;0012
            102;3.8;0025
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertEquals(1, students.length);
        assertEquals(102, students[0].getGroupNumber());
    }

    @Test
    void shouldSkipLinesWithInvalidAverageGrade() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;abc;0012
            102;3.8;0025
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertEquals(1, students.length);
        assertEquals(102, students[0].getGroupNumber());
    }

    @Test
    void shouldSkipLinesWithInvalidRecordBook() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;4.5;123
            102;3.8;0025
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertEquals(1, students.length);
        assertEquals(102, students[0].getGroupNumber());
        assertEquals("0025", students[0].getRecordBook());
    }

    @Test
    void shouldReturnEmptyArrayWhenFileDoesNotExist() {
        Path file = tempDir.resolve("missing.txt");

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

    @Test
    void shouldReturnEmptyArrayWhenFileIsEmpty() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, "");

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(5);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

    @Test
    void shouldReturnEmptyArrayWhenLengthIsZero() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;4.5;0012
            102;3.8;0025
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(0);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

    @Test
    void shouldReturnEmptyArrayWhenLengthIsNegative() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file, """
            101;4.5;0012
            102;3.8;0025
            """);

        FileDataReader reader = new FileDataReader(file.toString());

        Student[] students = reader.read(-1);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

}
