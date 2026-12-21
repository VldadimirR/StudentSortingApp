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
import java.util.Optional;
import java.util.Scanner;

public class ConsoleUi {

    private static final String INVALID_INPUT_MESSAGE =
            "Некорректный ввод, попробуйте снова";

    private static final String BACK_OPTION = "0. Назад";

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
        while (true) {
            Optional<Student[]> result = readData();

            if (result.isEmpty()) {
                return;
            }

            Student[] students = result.get();

            while (true) {
                SortStrategy strategy = choiceStrategy();

                if (strategy == null) {
                    break;
                }

                if (!sortStudents(students, strategy)) {
                    return;
                }
            }
        }
    }

    private boolean sortStudents(Student[] students, SortStrategy strategy) {
        Comparator<Student> comparator = choiceComparator(strategy);

        if (comparator == null) {
            return true;
        }

        long startTime = System.nanoTime();

        strategy.sort(students, comparator);

        long endTime = System.nanoTime();

        printArray(students);
        printExecutionTime(endTime - startTime);

        return askContinueSorting();
    }

    private Comparator<Student> choiceComparator(SortStrategy strategy) {
        if (strategy instanceof EvenOnlySortStrategy) {
            return choiceEvenSortingMethod();
        }

        return choiceSortingMethod();
    }

    private Comparator<Student> choiceEvenSortingMethod() {
        System.out.println("\n--- Способ сортировки ---");
        System.out.println("1. По номеру группы");
        System.out.println(BACK_OPTION);

        while (true) {
            int userInput = readInt("Выберите поле сортировки: ");

            if (userInput == 0) {
                return null;
            }

            if (userInput == 1) {
                System.out.println("Сортировка по номеру группы");
                return StudentComparator.byGroupNumber();
            }

            System.out.println(INVALID_INPUT_MESSAGE);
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
            System.out.println(INVALID_INPUT_MESSAGE);
        }
    }

    private void printExecutionTime(long nanos) {
        System.out.println("\n--- Время выполнения сортировки ---");
        System.out.printf("Время: %.6f мс%n", nanos / 1000000.0);
    }

    private Optional<Student[]> readData() {
        System.out.println("\n--- Источник данных ---");
        System.out.println("1. Из файла (src/resources/students.txt)");
        System.out.println("2. Случайные данные");
        System.out.println("3. Ввести вручную");
        System.out.println(BACK_OPTION);

        DataReader data = chooseDataReader(readInt("Выберите источник данных: "));

        if (data == null) {
            return Optional.empty();
        }

        return Optional.of(data.read(readArrayLength()));

    }

    private DataReader chooseDataReader(int userInput) {
        return switch (userInput) {
            case 0 -> null;
            case 1 -> readFileData();
            case 2 -> new RandomDataGenerator();
            case 3 -> new ConsoleDataReader(scanner);
            default -> {
                System.out.print(INVALID_INPUT_MESSAGE);
                yield null;
            }
        };
    }

    private DataReader readFileData() {
        while (true) {
            String path = readString("Введите путь к файлу (0 - назад): ");

            if (path.equals("0")) {
                return null;
            } else if (path.isEmpty()) {
                System.out.println("Путь к файлу не может быть пустым, попробуйте снова");
            } else {
                File file = new File(path);

                if (!file.exists() || !file.isFile() || !file.canRead()) {
                    System.out.println("Файл не найден или недоступен: " + path);
                } else {
                    return new FileDataReader(path);
                }
            }
        }
    }

    private int readArrayLength() {
        while (true) {
            int length = readInt("Укажите длину массива: ");

            if (length <= 0) {
                System.out.println("Длина массива должна быть положительной");
            } else if (length > 9999) {
                System.out.println("Длина массива не может быть больше 9999");
            } else {
                return length;
            }
        }
    }


    private Comparator<Student> choiceSortingMethod() {
        System.out.println("\n--- Способ сортировки ---");
        System.out.println("1. По номеру группы");
        System.out.println("2. По среднему баллу");
        System.out.println("3. По номеру зачетной книжки");
        System.out.println("4. Сортировка по всем полям");
        System.out.println(BACK_OPTION);

        Comparator<Student> comparator = null;

        while (comparator == null) {
            int userInput = readInt("Выберите поле сортировки: ");

            comparator = switch (userInput) {
                case 1 -> {
                    System.out.println("Сортировка по номеру группы");
                    yield StudentComparator.byGroupNumber();
                }
                case 2 -> {
                    System.out.println("Сортировка по среднему баллу");
                    yield StudentComparator.byAverageGrade();
                }
                case 3 -> {
                    System.out.println("Сортировка по номеру зачётной книжки");
                    yield StudentComparator.byRecordBookNumber();
                }
                case 4 -> {
                    System.out.println("Сортировка по всем полям");
                    yield StudentComparator.naturalOrder();
                }
                case 0 -> null;
                default -> {
                    System.out.println(INVALID_INPUT_MESSAGE);
                    yield null;
                }
            };

            if (userInput == 0) {
                return null;
            }
        }

        int direction = 0;

        while (direction != 1 && direction != 2) {
            direction = readInt(
                    "Выберите направление сортировки (1 - по возрастанию, 2 - по убыванию): "
            );

            if (direction != 1 && direction != 2) {
                System.out.println(INVALID_INPUT_MESSAGE);
            }
        }

        return direction == 2 ? comparator.reversed() : comparator;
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
        System.out.println(BACK_OPTION);

        while (true) {
            int inputUser = readInt("Выберите стратегию сортировки: ");

            SortStrategy strategy = switch (inputUser) {
                case 0 -> null;
                case 1 -> new BubbleSortStrategy();
                case 2 -> new InsertionSortStrategy();
                case 3 -> new SelectionSortStrategy();
                case 4 -> new QuickSortStrategy();
                case 5 -> new EvenOnlySortStrategy(
                        new BubbleSortStrategy(), Student::getGroupNumber);
                case 6 -> new EvenOnlySortStrategy(
                        new InsertionSortStrategy(), Student::getGroupNumber);
                case 7 -> new EvenOnlySortStrategy(
                        new SelectionSortStrategy(), Student::getGroupNumber);
                case 8 -> new EvenOnlySortStrategy(
                        new QuickSortStrategy(), Student::getGroupNumber);
                default -> null;
            };

            if (inputUser >= 0 && inputUser <= 8) {
                return strategy;
            }

            System.out.println(INVALID_INPUT_MESSAGE);
        }
    }

    private int readInt(String message) {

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
