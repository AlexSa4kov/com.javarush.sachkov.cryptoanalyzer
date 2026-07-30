package main.java.io;

import main.java.exception.FileProcessingException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileBufferedWriter implements TextWriter{

    @Override
    public BufferedWriter write(Path path) {
        try {
            return Files.newBufferedWriter(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FileProcessingException("Не удалось записать файл: " + path, e);
        }
    }
}
