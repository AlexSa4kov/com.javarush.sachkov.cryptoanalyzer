package main.java.service;

import main.java.exception.FileProcessingException;
import main.java.io.TextReader;
import main.java.io.TextWriter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Path;

public class FileTransformService {

    private final TextReader reader;
    private final TextWriter writer;
    private final TextTransformer transformer;

    public FileTransformService(TextReader reader,
                                TextWriter writer,
                                TextTransformer transformer) {
        this.reader = reader;
        this.writer = writer;
        this.transformer = transformer;
    }

    public void transform(Path inputPath, Path outputPath, int key) {
        // try-with-resources гарантирует закрытие потоков и освобождение памяти даже при ошибках
        try (BufferedReader bufferedReader = reader.read(inputPath);
             BufferedWriter bufferedWriter = writer.write(outputPath)) {

            transformer.transform(bufferedReader, bufferedWriter, key);

        } catch (IOException e) {

            throw new FileProcessingException("Ошибка при обработке файла: " + e.getMessage(), e);
        }
    }
}