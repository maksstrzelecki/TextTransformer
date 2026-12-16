package pl.put.poznan.transformer.logic.decorators;

import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Odwraca tekst, zachowując pozycje wielkich i małych liter.
 * Przykładowo {@code MirEk} zmienia się w {@code KerIm}.
 */
public final class InverseDecorator extends TransformerDecorator {
    private static final Pattern GRAPHEME = Pattern.compile("\\X");

    /** @param wrapped poprzednia transformacja w łańcuchu */
    public InverseDecorator(Transformer wrapped) {
        super(wrapped);
    }

    @Override
    protected String apply(String text) {
        // Jeden widoczny znak może składać się z kilku elementów, np. litery i akcentu.
        List<String> characters = new ArrayList<>();
        Matcher matcher = GRAPHEME.matcher(text);
        while (matcher.find()) {
            characters.add(matcher.group());
        }

        StringBuilder result = new StringBuilder(text.length());
        for (int i = 0; i < characters.size(); i++) {
            String original = characters.get(i);
            String reversed = characters.get(characters.size() - 1 - i);
            result.append(matchCase(original, reversed));
        }
        return result.toString();
    }

    /**
     * Dopasowuje wielkość litery do jej nowej pozycji.
     *
     * @param original znak, który zajmował tę pozycję przed odwróceniem
     * @param reversed znak pobrany z przeciwnego końca tekstu
     * @return dopasowany znak lub znak bez zmian, np. na pozycji po cyfrze
     */
    private String matchCase(String original, String reversed) {
        int reference = original.codePointAt(0);
        int letter = reversed.codePointAt(0);
        int adjusted;
        if (Character.isUpperCase(reference)) {
            adjusted = Character.toUpperCase(letter);
        } else if (Character.isLowerCase(reference)) {
            adjusted = Character.toLowerCase(letter);
        } else {
            return reversed;
        }

        // Zachowaj pozostałe elementy znaku, np. akcent.
        String suffix = reversed.substring(Character.charCount(letter));
        return Character.toString(adjusted) + suffix;
    }
}
