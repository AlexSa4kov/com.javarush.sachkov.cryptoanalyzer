package main.java.io;

import main.java.exception.FileProcessingException;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileTextReader implements TextReader {
    @Override
    public String read(Path path) {
        StringBuilder result = new StringBuilder();

        try (BufferedReader reader = Files.newBufferedReader(
                path,
                StandardCharsets.UTF_8
        )) {
            int symbol;

            while ((symbol = reader.read()) != -1) {
                result.append((char) symbol);
            }

            return result.toString();
        } catch (IOException e) {
            throw new FileProcessingException(
                    "Не удалось прочитать файл: " + path,
                    e
            );
        }
    }
}
