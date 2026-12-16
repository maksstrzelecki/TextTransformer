package pl.put.poznan.transformer.logic;

import pl.put.poznan.transformer.logic.decorators.UpperDecorator;
import pl.put.poznan.transformer.logic.decorators.LowerDecorator;
import pl.put.poznan.transformer.logic.decorators.RemoveDuplicatesDecorator;
import pl.put.poznan.transformer.logic.decorators.CapitalizeDecorator;
import pl.put.poznan.transformer.logic.decorators.InverseDecorator;
import pl.put.poznan.transformer.logic.decorators.ExpandDecorator;
import pl.put.poznan.transformer.logic.decorators.ShortenDecorator;
import pl.put.poznan.transformer.logic.decorators.UpperDecorator;

/** Wykonuje transformacje w kolejności podanej przez użytkownika. */
public final class TextTransformer implements Transformer {
    private final Transformer chain;

    /**
     * Buduje łańcuch dekoratorów. Pusta tablica pozostawia tekst bez zmian.
     *
     * @param transforms nazwy transformacji w kolejności wykonania
     * @throws IllegalArgumentException gdy nazwa jest nieznana lub ma wartość {@code null}
     */
    public TextTransformer(String[] transforms) {
        Transformer current = new BaseTransformer();
        for (String name : transforms) {
            if ("upper".equals(name)) {
                current = new UpperDecorator(current);
            } else if ("lower".equals(name)) {
                current = new LowerDecorator(current);
            } else if ("capitalize".equals(name)) {
                current = new CapitalizeDecorator(current);
            } else if ("inverse".equals(name)) {
                current = new InverseDecorator(current);
            } else if ("shorten".equals(name)) {
                current = new ShortenDecorator(current);
            } else if ("expand".equals(name)) {
                current = new ExpandDecorator(current);
            } else if ("dedup".equals(name)) {
                current = new RemoveDuplicatesDecorator(current);
            } else {
                throw new IllegalArgumentException("Unknown transformation: " + name);
            }
        }
        chain = current;
    }

    @Override
    public String transform(String text) {
        return chain.transform(text);
    }
}
