package pl.put.poznan.transformer.logic.decorators;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

public final class ShortenDecorator extends TransformerDecorator {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ShortenDecorator.class);

    public ShortenDecorator(Transformer wrapped) {
        super(wrapped);
    }

    @Override
    protected String apply(String text) {
        LOGGER.info("Shortening text");
        String original = text;

        text = text.replaceAll("(?iuU)\\bna przykład\\b", "np.");
        text = text.replaceAll("(?iuU)\\bmiędzy innymi\\b", "m.in.");
        text = text.replaceAll("(?iuU)\\bi tym podobne\\b", "itd.");

        LOGGER.debug("Text changed: {}", !original.equals(text));

        return text;
    }
}