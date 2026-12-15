package pl.put.poznan.transformer.logic.decorators;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

/**
 * Dekorator rozwijający wybrane skróty do ich pełnych form.
 * Obsługuje małe litery, wielką pierwszą literę oraz
 * skróty zapisane w całości wielkimi literami.
 */
public final class ExpandDecorator extends TransformerDecorator {

    /**
     * Logger wykorzystywany podczas rozwijania skrótów.
     */
    private static final Logger LOGGER =
            LoggerFactory.getLogger(ExpandDecorator.class);

    /**
     * Tworzy dekorator rozwijający skróty.
     *
     * @param wrapped transformacja opakowana przez dekorator
     */
    public ExpandDecorator(Transformer wrapped) {
        super(wrapped);
    }

    /**
     * Zamienia wybrane skróty na ich pełne formy.
     *
     * @param text tekst do przekształcenia
     * @return tekst zawierający rozwinięte skróty
     */
    @Override
    protected String apply(String text) {
        LOGGER.info("Expanding shortcuts");
        String original = text;

        text = text.replaceAll("(?U)\\bprof\\.(?!\\w)", "profesor");
        text = text.replaceAll("(?U)\\bProf\\.(?!\\w)", "Profesor");
        text = text.replaceAll("(?U)\\bPROF\\.(?!\\w)", "PROFESOR");

        text = text.replaceAll("(?U)\\bdr(?!\\w)", "doktor");
        text = text.replaceAll("(?U)\\bDr(?!\\w)", "Doktor");
        text = text.replaceAll("(?U)\\bDR(?!\\w)", "DOKTOR");

        text = text.replaceAll("(?U)\\bnp\\.(?!\\w)", "na przykład");
        text = text.replaceAll("(?U)\\bNp\\.(?!\\w)", "Na przykład");
        text = text.replaceAll("(?U)\\bNP\\.(?!\\w)", "NA PRZYKŁAD");

        text = text.replaceAll("(?U)\\bitd\\.(?!\\w)", "i tym podobne");
        text = text.replaceAll("(?U)\\bItd\\.(?!\\w)", "I tym podobne");
        text = text.replaceAll("(?U)\\bITD\\.(?!\\w)", "I TYM PODOBNE");

        LOGGER.debug("Text changed: {}", !original.equals(text));

        return text;
    }
}