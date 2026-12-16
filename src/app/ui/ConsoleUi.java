package app.ui;

import app.inputData.ConsoleDataReader;
import app.inputData.DataReader;
import app.inputData.FileDataReader;
import app.inputData.RandomDataGenerator;
import app.model.Student;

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
        /*System.out.println("2. Указать длину массива");
        System.out.println("3. Выбрать тип сортировки");
        System.out.println("4. Выбрать способ сортировки");*/
        System.out.println("0. Выход");
    }

    private void sorting() {

        Student[] students = readData();
        if (students == null) {
            return;
        }

        System.out.println("ЗАГЛУШКА: выбор компакратора");
        System.out.println("ЗАГЛУШКА: выбор стратегии");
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
}
