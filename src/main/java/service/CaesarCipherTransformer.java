package main.java.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CaesarCipherTransformer implements TextTransformer {
    private static final ArrayList<Character> ALPHABET = new ArrayList<>(List.of('а', 'б',
            'в','г', 'д', 'е','ё', 'ж', 'з', 'и','й','к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у',
            'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я', '.', ',', '«', '»',
            ':', '!', '?', ' '));

    @Override
    public String transform(String input, int key) {
       String result = input.chars()
               .mapToObj(ch -> (char) ch)
               .map(ch->shift(ch, key))
               .map(String::valueOf)
               .collect(Collectors.joining());

        return result;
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
