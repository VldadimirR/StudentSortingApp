package app.strategy;

import app.model.Student;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EvenOnlySortStrategyTest {

    @Test
    void shouldSortOnlyEvenGroupNumbers() {
        Student[] students = {
                createStudent(4),
                createStudent(3),
                createStudent(2),
                createStudent(5),
                createStudent(6)
        };

        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        strategy.sort(students, Comparator.comparingInt(Student::getGroupNumber));

        assertEquals(2, students[0].getGroupNumber());
        assertEquals(3, students[1].getGroupNumber());
        assertEquals(4, students[2].getGroupNumber());
        assertEquals(5, students[3].getGroupNumber());
        assertEquals(6, students[4].getGroupNumber());
    }

    @Test
    void shouldNotChangeArrayWhenAllGroupNumbersAreOdd() {
        Student[] students = {
                createStudent(5),
                createStudent(3),
                createStudent(1)
        };

        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        strategy.sort(students, Comparator.comparingInt(Student::getGroupNumber));

        assertEquals(5, students[0].getGroupNumber());
        assertEquals(3, students[1].getGroupNumber());
        assertEquals(1, students[2].getGroupNumber());
    }

    @Test
    void shouldSortAllStudentsWhenAllGroupNumbersAreEven() {
        Student[] students = {
                createStudent(6),
                createStudent(2),
                createStudent(4)
        };

        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        strategy.sort(students, Comparator.comparingInt(Student::getGroupNumber));

        assertEquals(2, students[0].getGroupNumber());
        assertEquals(4, students[1].getGroupNumber());
        assertEquals(6, students[2].getGroupNumber());
    }

    @Test
    void shouldNotChangeArrayWhenOnlyOneEvenGroupNumber() {
        Student[] students = {
                createStudent(5),
                createStudent(4),
                createStudent(3)
        };

        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        strategy.sort(students, Comparator.comparingInt(Student::getGroupNumber));

        assertEquals(5, students[0].getGroupNumber());
        assertEquals(4, students[1].getGroupNumber());
        assertEquals(3, students[2].getGroupNumber());
    }

    @Test
    void shouldHandleEmptyArray() {
        Student[] students = {};

        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        strategy.sort(students, Comparator.comparingInt(Student::getGroupNumber));

        assertEquals(0, students.length);
    }

    @Test
    void shouldThrowExceptionWhenArrayIsNull() {
        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        Comparator<Student> comparator =
                Comparator.comparingInt(Student::getGroupNumber);

        assertThrows(
                IllegalArgumentException.class,
                () -> strategy.sort(null, comparator)
        );
    }

    @Test
    void shouldThrowExceptionWhenComparatorIsNull() {
        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                new BubbleSortStrategy(),
                Student::getGroupNumber
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> strategy.sort(new Student[0], null)
        );
    }

    @Test
    void shouldThrowExceptionWhenDelegateIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EvenOnlySortStrategy(null, Student::getGroupNumber)
        );
    }

    @Test
    void shouldThrowExceptionWhenFieldExtractorIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EvenOnlySortStrategy(new BubbleSortStrategy(), null)
        );
    }

    @Test
    void shouldReturnDelegateNameWithEvenOnlySuffix() {
        SortStrategy delegate = new BubbleSortStrategy();
        EvenOnlySortStrategy strategy = new EvenOnlySortStrategy(
                delegate,
                Student::getGroupNumber
        );

        assertEquals(
                delegate.getName() + " (только чётные)",
                strategy.getName()
        );
    }

    private Student createStudent(int groupNumber) {
        return Student.builder()
                .groupNumber(groupNumber)
                .averageGrade(4.0)
                .recordBook(String.format("%04d", groupNumber))
                .build();
    }
}
