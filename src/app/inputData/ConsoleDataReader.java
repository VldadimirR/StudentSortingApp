package app.inputData;

import app.model.Student;
import app.validation.StudentValidator;

import java.util.Scanner;

public class ConsoleDataReader implements DataReader {

    private final Scanner scanner;

    private static final String INVALID_INPUT_PREFIX = "Неверный ввод: ";
    private static final String TRY_AGAIN_SUFFIX = ", попробуйте снова";

    public ConsoleDataReader(Scanner scanner) {
        this.scanner = scanner;
    }


    @Override
    public Student[] read(int length) {
        Student[] students = new Student[length];

        for (int i = 0; i < length; i++) {
            System.out.println("--- Данные студента " + (i + 1) + " ---");

            int groupNumber = readValidGroupNumber();
            double averageGrade = readValidAverageGrade();
            String recordBook = readValidRecordBook();

            students[i] = new Student.Builder()
                    .groupNumber(groupNumber)
                    .averageGrade(averageGrade)
                    .recordBook(recordBook)
                    .build();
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



    private int readValidGroupNumber() {
        while (true) {
            int groupNumber = readInt("Введите номер группы: ");

            try {
                StudentValidator.validateGroupNumber(groupNumber);
                return groupNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(INVALID_INPUT_PREFIX + e.getMessage()
                        + TRY_AGAIN_SUFFIX);
            }
        }
    }

    private double readValidAverageGrade() {
        while (true) {
            double averageGrade = readDouble("Введите средний балл: ");

            try {
                StudentValidator.validateAverageGrade(averageGrade);
                return averageGrade;
            } catch (IllegalArgumentException e) {
                System.out.println(INVALID_INPUT_PREFIX + e.getMessage()
                        + TRY_AGAIN_SUFFIX);
            }
        }
    }

    private String readValidRecordBook() {
        while (true) {
            String recordBook = readString("Введите номер зачетной книжки: ");

            try {
                StudentValidator.validateRecordBook(recordBook);
                return recordBook;
            } catch (IllegalArgumentException e) {
                System.out.println(INVALID_INPUT_PREFIX + e.getMessage()
                        + TRY_AGAIN_SUFFIX);
            }
        }
    }







}


