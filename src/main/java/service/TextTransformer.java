package main.java.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public interface TextTransformer {
    void transform(BufferedReader reader, BufferedWriter writer, int key) throws IOException;
}