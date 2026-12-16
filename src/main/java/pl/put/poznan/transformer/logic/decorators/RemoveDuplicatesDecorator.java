package pl.put.poznan.transformer.logic.decorators;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

/**
 * Usuwa powtarzające się wyrazy stojące bezpośrednio obok siebie
 */
public final class RemoveDuplicatesDecorator extends TransformerDecorator {

    /**
     * Tworzy dekorator usuwający sąsiadujące powtórzenia wyrazów.
     *
     * @param wrapped poprzednia transformacja w łańcuchu
     */
    public RemoveDuplicatesDecorator(Transformer wrapped) {
        super(Objects.requireNonNull(wrapped, "wrapped must not be null"));
    }

    @Override
    protected String apply(String text) {
        String[] parts = text.split(" ", -1);
        List<String> result = new ArrayList<>(parts.length);
        String previous = null;

        for (String part : parts) {
            if (!part.isEmpty() && part.equals(previous)) {
                continue;
            }
            result.add(part);
            previous = part.isEmpty() ? null : part;
        }

        return String.join(" ", result);
    }
}
