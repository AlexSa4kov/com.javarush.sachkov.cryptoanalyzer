package main.java;


import main.java.io.FileTextReader;
import main.java.io.FileTextWriter;
import main.java.io.TextReader;
import main.java.io.TextWriter;
import main.java.service.CaesarCipherTransformer;
import main.java.service.FileTransformService;
import main.java.service.TextTransformer;
import main.java.ui.ConsoleApplication;
import main.java.ui.ConsoleFileTransformController;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        TextReader reader = new FileTextReader();
        TextWriter writer = new FileTextWriter();
        TextTransformer transformer = new CaesarCipherTransformer();

        FileTransformService service = new FileTransformService(
                reader,
                writer,
                transformer
        );

        Scanner scanner = new Scanner(System.in);

        ConsoleFileTransformController fileController =
                new ConsoleFileTransformController(scanner, service);

        ConsoleApplication application =
                new ConsoleApplication(scanner, fileController);

        application.start();
    }
}
