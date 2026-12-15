package pl.put.poznan.transformer.logic.decorators;

import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

/**
 * Zamienia na wielką literę pierwszy znak będący literą w każdym fragmencie
 * tekstu rozdzielonym spacją (po pominięciu wybranych znaków na początku).
 */
public final class CapitalizeDecorator extends TransformerDecorator {
    private static final Locale LOCALE = Locale.ROOT;
    private static final Set<Character> SKIP_PREFIX_CHARS =
        Set.of('"', '\'', '(', '[', '{', '-');

    /**
     * Tworzy dekorator kapitalizujący wyrazy.
     *
     * @param wrapped poprzednia transformacja w łańcuchu
     */
    public CapitalizeDecorator(Transformer wrapped) {
        super(Objects.requireNonNull(wrapped, "wrapped must not be null"));    }

    @Override
    protected String apply(String text) {
        String[] parts = text.split(" ", -1);
        for (int i = 0; i < parts.length; i++) {
            parts[i] = capitalizePart(parts[i]);
        }
        return String.join(" ", parts);
    }

    private String capitalizePart(String part) {
        if (part.isEmpty()) {
            return part;
        }

        int i = 0;
        while (i < part.length() && SKIP_PREFIX_CHARS.contains(part.charAt(i))) {
            i++;
        }
        if (i >= part.length() || !Character.isLetter(part.charAt(i))) {
            return part;
        }

        String prefix = part.substring(0, i);
        String upperChar = String.valueOf(part.charAt(i)).toUpperCase(LOCALE);
        String suffix = part.substring(i + 1);
        return prefix + upperChar + suffix;
    }
}

