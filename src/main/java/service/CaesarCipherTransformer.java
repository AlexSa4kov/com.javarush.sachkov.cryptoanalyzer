package main.java.service;

import java.util.ArrayList;
import java.util.List;


public class CaesarCipherTransformer implements TextTransformer {
    private static final ArrayList<Character> ALPHABET = new ArrayList<>(List.of('а', 'б',
            'в','г', 'д', 'е','ё', 'ж', 'з', 'и','й','к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у',
            'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я', '.', ',', '«', '»',
            ':', '!', '?', ' '));

    @Override
    public String transform(String input, int key) {
        StringBuilder builder = new StringBuilder(input.length());
        for(char ch : input.toCharArray()) {
            builder.append(shift(ch, key));
        }

        return builder.toString();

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
