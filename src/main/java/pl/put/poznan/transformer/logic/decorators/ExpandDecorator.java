package pl.put.poznan.transformer.logic.decorators;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.put.poznan.transformer.logic.Transformer;
import pl.put.poznan.transformer.logic.TransformerDecorator;

public final class ExpandDecorator extends TransformerDecorator {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ExpandDecorator.class);

    public ExpandDecorator(Transformer wrapped) {
        super(wrapped);
    }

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