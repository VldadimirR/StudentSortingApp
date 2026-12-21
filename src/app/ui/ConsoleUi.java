package app.ui;

import app.comparator.StudentComparator;
import app.inputData.ConsoleDataReader;
import app.inputData.DataReader;
import app.inputData.FileDataReader;
import app.inputData.RandomDataGenerator;
import app.model.Student;
import app.strategy.SortStrategy;
import app.strategy.BubbleSortStrategy;
import app.strategy.InsertionSortStrategy;
import app.strategy.SelectionSortStrategy;
import app.strategy.QuickSortStrategy;
import app.strategy.EvenOnlySortStrategy;

import java.io.File;
import java.util.Comparator;
import java.util.Scanner;

public class ConsoleUi {

    Scanner scanner = new Scanner(System.in);

    public void start() {

        while (true) {
            printMainMenu();
            int userInput = readInt("\nВыберите пункт меню: ");

            switch (userInput) {
                case 0 -> {
                    System.out.println("Выход из программы");
                    return;
                }
                case 1 -> sorting();
                default -> System.out.print("Нет такого варианта, попробуйте снова: ");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n*** Приложение для сортировки списка студентов ***");
        System.out.println("\n=== Главное меню ===\n");
        System.out.println("1. Выполнить сортировку");
        System.out.println("0. Выход");
    }

    private void sorting() {
        Student[] students = readData();
        if (students == null) {
            return;
        }

        while (true) {
            Comparator<Student> comparator = choiceSortingMethod();
            if (comparator == null) return;

            SortStrategy strategy = choiceStrategy();
            if (strategy == null) return;

            long startTime = System.nanoTime();
            strategy.sort(students, comparator);
            long endTime = System.nanoTime();
            long durationNanos = endTime - startTime;

            printArray(students);
            printExecutionTime(durationNanos);

            if (!askContinueSorting()) return;
        }
    }

    private boolean askContinueSorting() {
        System.out.println("\nХотите выполнить ещё одну сортировку этого же массива?");
        System.out.println("1. Да");
        System.out.println("0. Нет, вернуться в главное меню");

        while (true) {
            int input = readInt("Ваш выбор: ");
            if (input == 1) return true;
            if (input == 0) return false;
            System.out.println("Некорректный ввод. Попробуйте снова");
        }
    }

    private void printExecutionTime(long nanos) {
        System.out.println("\n--- Время выполнения сортировки ---");
        System.out.printf("Время: %.6f мс%n", nanos / 1000000.0);
    }

    private Student[] readData() {

        System.out.println("\n--- Источник данных ---");
        System.out.println("1. Из файла (src/resources/students.txt)");
        System.out.println("2. Случайные данные");
        System.out.println("3. Ввести вручную");
        System.out.println("0. Назад");

        int userInput = readInt("Выберите источник данных: ");

        DataReader data;

        switch (userInput) {
            case 0 -> {
                return null;
            }
            case 1 -> {
                String path;
                while (true) {
                    path = readString("Введите путь к файлу (0 - назад): ");
                    if (path.isEmpty()) {
                        System.out.println("Путь к файлу не может быть пустым, попробуйте снова");
                        continue;
                    } else if (path.equals("0")) return null;

                    File file = new File(path);

                    if(!file.exists() || !file.isFile() || !file.canRead()) {
                        System.out.println("Файл не найден или недоступен: " + path);
                        continue;
                    }

                    data = new FileDataReader(path);
                    break;
                }
            }
            case 2 -> data = new RandomDataGenerator();
            case 3 -> data = new ConsoleDataReader(scanner);
            default -> {
                System.out.print("Некорректный ввод, попробуйте снова: ");
                return null;
            }
        }

        int length = 0;
        while (true) {
            length = readInt("Укажите длину массива: ");
            if (length <= 0) {
                System.out.println("Длина массива должна быть положительной");
            } else if (length > 9999) {
                System.out.println("Длина массива не может быть больше 9999");
            } else break;
        }

        return data.read(length);
    }

    private Comparator<Student> choiceSortingMethod() {
        Comparator<Student> comparator;
        System.out.println("\n--- Способ сортировки ---");
        System.out.println("1. По номеру группы");
        System.out.println("2. По среднему баллу");
        System.out.println("3. По номеру зачетной книжки");
        System.out.println("4. Сортировка по всем полям");
        System.out.println("0. Назад");

        while (true) {
            int userInput = readInt("Выберите поле сортировки: ");
            switch (userInput) {
                case 0 -> {
                    return null;
                }
                case 1 -> {
                    System.out.println("Сортировка по номеру группы");
                    comparator = StudentComparator.byGroupNumber();
                }
                case 2 -> {
                    System.out.println("Сортировка по среднему баллу");
                    comparator = StudentComparator.byAverageGrade();
                }
                case 3 -> {
                    System.out.println("Сортировка по номеру зачётной книжки");
                    comparator = StudentComparator.byRecordBookNumber();
                }
                case 4 -> {
                    System.out.println("Сортировка по всем полям");
                    comparator = StudentComparator.naturalOrder();
                }
                default -> {
                    System.out.println("Некорректный ввод, попробуйте снова");
                    continue;
                }
            }
            break;
        }

        while (true) {
            int direction = readInt("Выберите направление сортировки (1 - по возрастанию, 2 - по убыванию): ");
            if (direction == 2) {
                comparator = comparator.reversed();
                break;
            } else if (direction == 1) break;
            else System.out.println("Некорректный ввод, попробуйте снова");
        }

        return comparator;
    }

    private SortStrategy choiceStrategy() {
        System.out.println("\n--- Стратегия сортировки ---");
        System.out.println("1. Пузырьковая сортировка");
        System.out.println("2. Сортировка вставками");
        System.out.println("3. Сортировка выбором");
        System.out.println("4. Быстрая сортировка (QuickSort)");
        System.out.println("5. Пузырьковая (только чётные)");
        System.out.println("6. Вставками (только чётные)");
        System.out.println("7. Выбором (только чётные)");
        System.out.println("8. QuickSort (только чётные)");
        System.out.println("0. Назад");

        while (true) {
            int inputUser = readInt("Выберите стратегию сортировки: ");
            return switch (inputUser) {
                case 0 -> null;
                case 1 -> new BubbleSortStrategy();
                case 2 -> new InsertionSortStrategy();
                case 3 -> new SelectionSortStrategy();
                case 4 -> new QuickSortStrategy();
                case 5 -> new EvenOnlySortStrategy(new BubbleSortStrategy(), Student::getGroupNumber);
                case 6 -> new EvenOnlySortStrategy(new InsertionSortStrategy(), Student::getGroupNumber);
                case 7 -> new EvenOnlySortStrategy(new SelectionSortStrategy(), Student::getGroupNumber);
                case 8 -> new EvenOnlySortStrategy(new QuickSortStrategy(), Student::getGroupNumber);
                default -> {
                    System.out.println("Некорректный ввод. Попробуйте снова");
                    yield null;
                }
            };
        }
    }

    private int readInt(String message) {
        int result = 0;

        System.out.print(message);

        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Неверный ввод, введите целое число: ");
            }
        }
    }

    private String readString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private void printArray(Student[] students) {
        System.out.println("\n--- Сортированный список студентов ---");
        if (students.length == 0) {
            System.out.println("Список пуст");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
