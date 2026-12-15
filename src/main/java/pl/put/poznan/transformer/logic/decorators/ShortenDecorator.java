package pl.put.poznan.transformer.logic.decorators;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

/**
 * Dekorator zamieniający wybrane frazy na ich skróty.
 * Wielkość liter w tekście nie ma znaczenia.
 */
public final class ShortenDecorator extends TransformerDecorator {

    /**
     * Logger wykorzystywany podczas skracania tekstu.
     */
    private static final Logger LOGGER =
            LoggerFactory.getLogger(ShortenDecorator.class);

    /**
     * Tworzy dekorator skracający frazy.
     *
     * @param wrapped transformacja opakowana przez dekorator
     */
    public ShortenDecorator(Transformer wrapped) {
        super(wrapped);
    }

    /**
     * Zamienia wybrane frazy na odpowiadające im skróty.
     *
     * @param text tekst do przekształcenia
     * @return tekst zawierający skrócone frazy
     */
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