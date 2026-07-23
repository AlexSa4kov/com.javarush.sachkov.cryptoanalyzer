package main.java.ui;


import main.java.exception.ApplicationException;

import java.util.Scanner;

public class ConsoleApplication {

    private final Scanner scanner;
    private final ConsoleFileTransformController fileController;

    public ConsoleApplication(Scanner scanner,
                              ConsoleFileTransformController fileController) {
        this.scanner = scanner;
        this.fileController = fileController;
    }

    public void start() {
        boolean running = true;
        boolean cript;

        while (running) {
            printMenu();

            String command = scanner.nextLine().trim();

            try {
                switch (command) {
                    case "1":
                        cript = true;//маркер - шифр
                        fileController.run(cript);
                        break;
                    case "2":
                        cript = false;
                        fileController.run(cript);
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Неизвестная команда: " + command);
                        System.out.println();
                }
            } catch (ApplicationException e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println();
            } catch (Exception e) {
                System.out.println("Непредвиденная ошибка: " + e.getMessage());
                System.out.println();
            }
        }

        System.out.println("Программа завершена.");
    }

    private void printMenu() {
        System.out.println("Я ПРОГРАММА ШИФРОВАЛЬЩИК/ДЕШИФРОВАЛЬЩИК");
        System.out.println("===== МЕНЮ =====");
        System.out.println("1 — Зашифровать -> Введите путь к файлу; Введите ключ");
        System.out.println("2 — Расшифровать -> Введите путь к файлу; Введите ключ");
        System.out.println("0 — выход");
        System.out.print("Выберите действие: ");
    }
}
