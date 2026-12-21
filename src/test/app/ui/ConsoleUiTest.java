package app.ui;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleUiTest {

    @Test
    void shouldExitWhenUserEntersZero() {
        String output = runConsole("0\n");

        assertTrue(output.contains("Выход из программы"));
    }

    @Test
    void shouldReturnToMainMenuWhenUserCancelsDataSourceSelection() {
        String output = runConsole("1\n0\n0\n");

        assertTrue(output.contains("--- Источник данных ---"));
        assertTrue(output.contains("Выход из программы"));
    }

    @Test
    void shouldReturnToMainMenuWhenUserSelectsInvalidDataSource() {
        String output = runConsole("1\n5\n0\n");

        assertTrue(output.contains("Некорректный ввод, попробуйте снова"));
        assertTrue(output.contains("Выход из программы"));
    }

    @Test
    void shouldAskAgainWhenArrayLengthIsNotPositive() {
        String output = runConsole("1\n2\n0\n3\n0\n0\n0\n");

        assertTrue(output.contains("Длина массива должна быть положительной"));
    }

    @Test
    void shouldAskAgainWhenUserEntersTextInsteadOfNumber() {
        String output = runConsole("abc\n0\n");

        assertTrue(output.contains("Неверный ввод, введите целое число"));
        assertTrue(output.contains("Выход из программы"));
    }

    @Test
    void shouldAllowSelectingGroupNumberSorting() {
        String output = runConsole("1\n2\n2\n1\n1\n1\n0\n0\n");

        assertTrue(output.contains("--- Способ сортировки ---"));
    }

    @Test
    void shouldAllowSelectingAverageGradeSorting() {
        String output = runConsole("1\n2\n2\n1\n2\n1\n0\n0\n");

        assertTrue(output.contains("--- Способ сортировки ---"));
    }


    @Test
    void shouldAllowSelectingRecordBookSorting() {
        String output = runConsole("1\n2\n2\n1\n3\n1\n0\n0\n");

        assertTrue(output.contains("--- Способ сортировки ---"));
    }

    @Test
    void shouldAllowSelectingDescendingOrder() {
        String output = runConsole("1\n2\n2\n1\n1\n2\n0\n0\n");

        assertTrue(output.contains("Сортировка по номеру группы"));
        assertTrue(output.contains("--- Стратегия сортировки ---"));
        assertTrue(output.contains("--- Сортированный список студентов ---"));
    }

    @Test
    void shouldAskAgainWhenSortingDirectionIsInvalid() {
        String output = runConsole("1\n2\n2\n1\n5\n1\n1\n0\n0\n");

        assertTrue(output.contains("Некорректный ввод, попробуйте снова"));
        assertTrue(output.contains("--- Стратегия сортировки ---"));
        assertTrue(output.contains("--- Сортированный список студентов ---"));
    }

    private String runConsole(String userInput) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayInputStream input =
                new ByteArrayInputStream(userInput.getBytes());

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (PrintStream testOut = new PrintStream(output)) {
            System.setIn(input);
            System.setOut(testOut);

            ConsoleUi ui = new ConsoleUi();
            ui.start();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        return output.toString();
    }








}