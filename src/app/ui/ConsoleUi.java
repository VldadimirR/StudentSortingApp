package app.ui;

import app.comparator.StudentComparator;
import app.inputData.ConsoleDataReader;
import app.inputData.DataReader;
import app.inputData.FileDataReader;
import app.inputData.RandomDataGenerator;
import app.model.Student;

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
        if (students == null) return;

        Comparator<Student> comparator = choiceSortingMethod();
        if (comparator == null) return;

//        System.out.println("ЗДЕСЬ СТРАТЕГИЯ");
//        Strategy<Student> strategy = choiceStrategy();
//        if (strategy == null) return;

//        strategy.sort(students, comparator);
        printArray(students);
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
        System.out.println("0. Назад");

        while (true) {

            int userInput = readInt("Выберите поле сортировки: ");

            switch (userInput) {
                case 0 -> {
                    return null;
                }
                case 1 -> {
                    comparator = StudentComparator.byGroupNumber(); //заглушка
                }
                case 2 -> {
                    comparator = StudentComparator.byAverageGrade(); //заглушка
                }
                case 3 -> {
                    comparator = StudentComparator.byRecordBookNumber(); //заглушка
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

//    private Strategy<Student> choiceStrategy() {
//        System.out.println("\n--- Стратегия сортировки ---");
//        System.out.println("1. стратегия1");
//        System.out.println("2. стратегия2");
//        System.out.println("0. Назад");
//
//        while (true) {
//            int inputUser = readInt("Выберите стратегию сортировки: ");
//
//            return switch (inputUser) {
//                case 0 -> null;
//                case 1 -> new SortStrategy1<>();
//                case 1 -> new SortStrategy2<>();
//                default -> {
//                    System.out.println("Некорректный ввод. Попробуйте снова");
//                    continue;
//                }
//            }
//        }
//    }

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
        System.out.println("### Сортированный список студентов ###");
        if (students.length == 0) {
            System.out.println("Список пуст");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
