package pl.put.poznan.transformer.logic.decorators;

import java.util.Locale;
import java.util.Objects;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

/** Zamienia wszystkie litery w tekście na małe. */
public final class LowerDecorator extends TransformerDecorator {
    private static final Locale PL_LOCALE = Locale.forLanguageTag("pl");

    /**
     * Tworzy dekorator zamieniający tekst na małe litery.
     *
     * @param wrapped poprzedni element w łańcuchu transformacji
     */
    public LowerDecorator(Transformer wrapped) {
        super(Objects.requireNonNull(wrapped, "wrapped must not be null"));
    }

    @Override
    protected String apply(String text) {
        return text.toLowerCase(PL_LOCALE);
    }
}
