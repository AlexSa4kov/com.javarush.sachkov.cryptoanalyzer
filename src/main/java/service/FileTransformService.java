package main.java.service;

import main.java.io.TextReader;
import main.java.io.TextWriter;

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
        String sourceText = reader.read(inputPath);
        String transformedText = transformer.transform(sourceText, key);
        writer.write(outputPath, transformedText);
    }
}
