package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextTransformerTest {
    @Test
    void emptyChainPreservesInput() {
        String[] transforms = {};
        Transformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("Ab");

        assertEquals("Ab", result);
    }

    @Test
    void rejectsMissingName() {
        String[] transforms = {null};

        assertThrows(IllegalArgumentException.class, () -> {
            new TextTransformer(transforms);
        });
    }
}
