package app.inputData;

import app.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ConsoleDataReaderTest {

    @Test
    void shouldReturnArrayWithRequestedLength() {
        ConsoleDataReader reader = new ConsoleDataReader();

        Student[] students = reader.read(5);

        assertEquals(5, students.length);
    }

    @Test
    void shouldReturnArrayWithNullElements() {
        ConsoleDataReader reader = new ConsoleDataReader();

        Student[] students = reader.read(3);

        assertNotNull(students);
        assertNull(students[0]);
        assertNull(students[1]);
        assertNull(students[2]);
    }

    @Test
    void shouldReturnEmptyArrayWhenLengthIsZero() {
        ConsoleDataReader reader = new ConsoleDataReader();

        Student[] students = reader.read(0);

        assertNotNull(students);
        assertEquals(0, students.length);
    }

    @Test
    void shouldThrowExceptionWhenLengthIsNegative() {
        ConsoleDataReader reader = new ConsoleDataReader();

        assertThrows(
                NegativeArraySizeException.class,
                () -> reader.read(-1)
        );
    }
}
