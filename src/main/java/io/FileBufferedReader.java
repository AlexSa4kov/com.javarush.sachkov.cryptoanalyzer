package main.java.io;

import main.java.exception.FileProcessingException;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileBufferedReader implements TextReader{
    @Override
    public BufferedReader read(Path path) {
        try {
            return Files.newBufferedReader(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FileProcessingException("Не удалось прочитать файл: " + path, e);
        }
    }
}
