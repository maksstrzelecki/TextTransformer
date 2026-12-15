package pl.put.poznan.transformer.logic.decorators;

import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

public final class ShortenDecorator extends TransformerDecorator {

    public ShortenDecorator(Transformer wrapped) {
        super(wrapped);
    }

    @Override
    protected String apply(String text) {
        text = text.replaceAll("(?iuU)\\bna przykład\\b", "np.");
        text = text.replaceAll("(?iuU)\\bmiędzy innymi\\b", "m.in.");
        text = text.replaceAll("(?iuU)\\bi tym podobne\\b", "itd.");

        return text;
    }
}