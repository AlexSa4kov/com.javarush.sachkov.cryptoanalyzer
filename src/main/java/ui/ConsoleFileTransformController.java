package main.java.ui;

import main.java.exception.UserInputException;
import main.java.service.FileTransformService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ConsoleFileTransformController {

    private final Scanner scanner;
    private final FileTransformService service;

    public ConsoleFileTransformController(Scanner scanner,
                                          FileTransformService service) {
        this.scanner = scanner;
        this.service = service;
    }

    public void run(boolean cript) {
        System.out.println();
        System.out.println("===== ПРЕОБРАЗОВАНИЕ UTF-8 ФАЙЛА =====");

        Path inputPath = readInputPath();
        Integer key = readInputKey();// запрос на введение ключа отдельным методом
        Path outputPath = readyOutputPath(inputPath);
        if (cript) {// если ключ шифр - такоето
            service.transform(inputPath, outputPath, key);
        } else {
            service.transform(inputPath, outputPath, -key);
        }
        // если ключ дешифр - такоето


        System.out.println("Готово!");
        System.out.println("Результат записан в файл: " + outputPath.toAbsolutePath());
        System.out.println();
    }

    private Path readInputPath() {
        System.out.print("Введите путь к  файлу: ");
        String input = scanner.nextLine().trim();

        if (input.isBlank()) {
            throw new UserInputException("Путь к  файлу не может быть пустым");
        }

        Path path = Path.of(input);

        if (!Files.exists(path)) {
            throw new UserInputException("Файл не найден: " + path);
        }

        if (!Files.isRegularFile(path)) {
            throw new UserInputException("Это не текстовый файл: " + path);
        }

        return path;
    }
    //проверка на число, проверка на пустое поле
    private int readInputKey() {
        System.out.print("Введите ключ: ");
        String input = scanner.nextLine().trim();

        if (input.isBlank()) {
            throw new UserInputException("Путь к  файлу не может быть пустым");
        }

        int key = Integer.valueOf(input);

        return key;
    }

    private Path readyOutputPath(Path inputPath) {
        String newPath = String.valueOf(inputPath.toAbsolutePath());
        int dotIndex = newPath.lastIndexOf('.');
        String firstPart = newPath.substring(0, dotIndex);
        String lastPart = newPath.substring(dotIndex);

        return Path.of(firstPart + "_new" + lastPart);
    }
}
