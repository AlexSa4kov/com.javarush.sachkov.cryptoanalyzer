package main.java.io;

import java.io.BufferedWriter;
import java.nio.file.Path;

public interface TextWriter {
    BufferedWriter write(Path path);
}

