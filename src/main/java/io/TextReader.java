package main.java.io;

import java.io.BufferedReader;
import java.nio.file.Path;

public interface TextReader {
    BufferedReader read(Path path);
}
