package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShortenDecoratorTest {

    private final TextTransformer transformer =
            new TextTransformer(new String[]{"shorten"});

    @Test
    void shortenPhrases() {
        assertEquals("np. m.in. itd.",
                transformer.transform("na przykład między innymi i tym podobne"));
    }

    @Test
    void ignoreCase() {
        assertEquals("np. m.in.",
                transformer.transform("NA PRZYKŁAD Między Innymi"));
    }

    @Test
    void noChanges() {
        assertEquals("na przykładowy tekst",
                transformer.transform("na przykładowy tekst"));
    }
}