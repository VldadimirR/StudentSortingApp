package app.ui;

import app.inputData.ConsoleDataReader;
import app.inputData.DataReader;
import app.inputData.FileDataReader;
import app.inputData.RandomDataGenerator;
import app.model.Student;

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
                default -> System.out.println("Нет такого варианта, попробуйте снова");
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
    }

    private int readInt(String message) {
        int result = 0;

        System.out.println(message);

        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод: введите целое число");
            }
        }
    }

    private Student[] readData() {

        System.out.println("\n--- Источник данных ---");
        System.out.println("1. Из файла");
        System.out.println("2. Случайные данные");
        System.out.println("3. Ввести вручную");
        System.out.println("0. Назад");

        int userInput = readInt("Выберите источник данных: ");

        DataReader data;

        switch (userInput) {
            case 0 -> {
                return null;
            }
            case 1 -> data = new FileDataReader();
            case 2 -> data = new RandomDataGenerator();
            case 3 -> data = new ConsoleDataReader();
            default -> {
                System.out.println("Некорректный ввод. Попробуйте снова");
                return null;
            }
        }

        int length = 0;
        while (true) {
            length = readInt("Укажите длину массива: ");
            if (length <= 0) {
                System.out.println("Длина массива должна быть положительной");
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
                    comparator = Comparator.comparing(Student::getGroupNumber); //заглушка
                }
                case 2 -> {
                    comparator = Comparator.comparing(Student::getAverageGrade); //заглушка
                }
                case 3 -> {
                    comparator = Comparator.comparing(Student::getRecordBook); //заглушка
                }
                default -> {
                    System.out.println("Некорректный ввод. Попробуйте снова");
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
            } else if (direction != 1) {
                System.out.println("Некорректный ввод. Попробуйте снова");
            }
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
}
