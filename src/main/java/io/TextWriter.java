package main.java.io;

import java.nio.file.Path;

public interface TextWriter {
    void write(Path path, String text);
}

