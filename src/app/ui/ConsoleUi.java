package app.ui;

import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class ConsoleUi {

    Scanner scanner = new Scanner(System.in);
    public void start() {
        printMainMenu();
    }

    private void printMainMenu() {
        System.out.println("\n*** Приложение для сортировки списка студентов ***");
        System.out.println("\n=== Главное меню ===\n");
        System.out.println("1. Выбрать источник данных");
        System.out.println("2. Указать длину массива");
        System.out.println("3. Выбрать тип сортировки");
        System.out.println("4. Выбрать способ сортировки");
        System.out.println("0. Выход");
    }
}
