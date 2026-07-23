package main.java.io;


import main.java.exception.FileProcessingException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileTextWriter implements TextWriter {
    @Override
    public void write(Path path, String text) {
        try {
            Path parent = path.toAbsolutePath().getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            try (BufferedWriter writer = Files.newBufferedWriter(
                    path,
                    StandardCharsets.UTF_8
            )) {
                writer.write(text);
            }
        } catch (IOException e) {
            throw new FileProcessingException(
                    "Не удалось записать файл: " + path,
                    e
            );
        }
    }
}
