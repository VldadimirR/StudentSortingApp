package app.inputData;

import app.model.Student;
import app.validation.StudentValidator;

import java.util.Scanner;

public class ConsoleDataReader implements DataReader {

    private final Scanner scanner;

    public ConsoleDataReader(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Student[] read(int length) {
        Student[] students = new Student[length];

        for (int i = 0; i < length; i++) {

            while (true) {
                System.out.println("--- Данные студента " + (i + 1) + " ---");

                int groupNumber = readInt("Введите номер группы: ");
                double averageGrade = readDouble("Введите средний балл: ");
                String recordBook = readString("Введите номер зачетной книжки: ");

                Student student = new Student.Builder()
                        .groupNumber(groupNumber)
                        .averageGrade(averageGrade)
                        .recordBook(recordBook)
                        .build();

                try {
                    StudentValidator.validate(student);
                    students[i] = student;
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Неверный ввод: " + e.getMessage() + ", попробуйте снова");
                }
            }
        }
        return students;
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

    private double readDouble(String message) {
        System.out.print(message);

        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод, введите число: ");
            }
        }
    }

    private String readString(String message) {
        while (true) {
            System.out.println(message);
            String line = scanner.nextLine().trim();
            if(!line.isEmpty()) return line;
            System.out.println("Неверный ввод, строка не может быть пустой. Попробуйте снова: ");
        }
    }
}


