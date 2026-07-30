package main.java.service;

import main.java.exception.FileProcessingException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class CaesarCipherTransformer implements TextTransformer {
    private static final ArrayList<Character> ALPHABET = new ArrayList<>(List.of('а', 'б',
            'в','г', 'д', 'е','ё', 'ж', 'з', 'и','й','к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у',
            'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я', '.', ',', '«', '»',
            ':', '!', '?', ' '));

    private static final int BUFFER_SIZE = 8192;

    @Override
    public void transform(BufferedReader reader, BufferedWriter writer, int key) throws IOException {
        char[] buffer = new char[BUFFER_SIZE];
        int charsRead;

        // Читаем порциями по 8KB за раз
        while ((charsRead = reader.read(buffer, 0, BUFFER_SIZE)) != -1) {

            // Трансформируем только прочитанные символы
            for (int i = 0; i < charsRead; i++) {
                buffer[i] = shift(buffer[i], key);
            }

            // Записываем порцию в выходной файл
            writer.write(buffer, 0, charsRead);
        }

        // Сбрасываем остатки из буфера записи
        writer.flush();
    }

    private char shift(char ch, int key) {
        int index = ALPHABET.indexOf(ch);

        if (index == -1) {
            return ch;
        }
        int size = ALPHABET.size();
        int newIndex = (index + (key % size) + size) % size;


        return ALPHABET.get(newIndex);
    }
}
