package app.strategy;

import app.comparator.StudentComparator;
import app.model.Student;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

public class SelectionSortStrategyTest {

    @Test
    void shouldSortStudentsByGroupNumberAscending() {
        Student[] students = {
                Student.builder().groupNumber(3).averageGrade(4.0).recordBook("0003").build(),
                Student.builder().groupNumber(1).averageGrade(3.5).recordBook("0001").build(),
                Student.builder().groupNumber(2).averageGrade(4.5).recordBook("0002").build()
        };

        Student[] expected = {
                students[1],
                students[2],
                students[0]
        };

        SelectionSortStrategy strategy = new SelectionSortStrategy();

        strategy.sort(students, StudentComparator.byGroupNumber());

        assertArrayEquals(expected, students);
    }

    @Test
    void shouldSortStudentsByGroupNumberDescending() {
        Student[] students = {
                Student.builder().groupNumber(1).averageGrade(3.5).recordBook("0001").build(),
                Student.builder().groupNumber(3).averageGrade(4.0).recordBook("0003").build(),
                Student.builder().groupNumber(2).averageGrade(4.5).recordBook("0002").build()
        };

        Student[] expected = {
                students[1],
                students[2],
                students[0]
        };

        SelectionSortStrategy strategy = new SelectionSortStrategy();

        strategy.sort(students, StudentComparator.byGroupNumber().reversed());

        assertArrayEquals(expected, students);
    }

    @Test
    void shouldHandleEmptyArray() {
        Student[] students = {};

        SelectionSortStrategy strategy = new SelectionSortStrategy();

        assertDoesNotThrow(() ->
                strategy.sort(students, StudentComparator.byGroupNumber()));

        assertEquals(0, students.length);
    }

    @Test
    void shouldHandleArrayWithOneStudent() {
        Student[] students = {
                Student.builder()
                        .groupNumber(5)
                        .averageGrade(4.5)
                        .recordBook("0005")
                        .build()
        };

        Student[] expected = students.clone();

        SelectionSortStrategy strategy = new SelectionSortStrategy();

        strategy.sort(students, StudentComparator.byGroupNumber());

        assertArrayEquals(expected, students);
    }

    @Test
    void shouldSortStudentsWithDuplicateGroupNumbers() {
        Student[] students = {
                Student.builder().groupNumber(2).averageGrade(4.0).recordBook("0002").build(),
                Student.builder().groupNumber(1).averageGrade(3.5).recordBook("0001").build(),
                Student.builder().groupNumber(2).averageGrade(4.5).recordBook("0003").build()
        };

        SelectionSortStrategy strategy = new SelectionSortStrategy();

        strategy.sort(students, StudentComparator.byGroupNumber());

        assertEquals(1, students[0].getGroupNumber());
        assertEquals(2, students[1].getGroupNumber());
        assertEquals(2, students[2].getGroupNumber());
    }

    @Test
    void shouldThrowExceptionWhenArrayIsNull() {
        SelectionSortStrategy strategy = new SelectionSortStrategy();
        Comparator<Student> comparator = StudentComparator.byGroupNumber();

        assertThrows(IllegalArgumentException.class, () ->
                strategy.sort(null, comparator));
    }

    @Test
    void shouldThrowExceptionWhenComparatorIsNull() {
        Student[] students = {
                Student.builder()
                        .groupNumber(1)
                        .averageGrade(4.0)
                        .recordBook("0001")
                        .build()
        };

        SelectionSortStrategy strategy = new SelectionSortStrategy();

        assertThrows(IllegalArgumentException.class, () ->
                strategy.sort(students, null));
    }


}
