package pl.put.poznan.transformer.logic.decorators;

import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

/** Zamienia litery na wielkie zgodnie z domyślnymi ustawieniami językowymi Javy. */
public final class UpperDecorator extends TransformerDecorator {

    /** @param wrapped poprzednia transformacja w łańcuchu */
    public UpperDecorator(Transformer wrapped) {
        super(wrapped);
    }

    @Override
    protected String apply(String text) {
        return text.toUpperCase();
    }
}
