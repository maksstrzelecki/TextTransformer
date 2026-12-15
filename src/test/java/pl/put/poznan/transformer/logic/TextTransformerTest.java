package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class TextTransformerTest {
    @ParameterizedTest
    @CsvSource({
        "MirEk, KerIm",
        "abc, cba",
        "ABC, CBA",
        "Abc, Cba",
        "12345, 54321",
        "żółć, ćłóż",
        "A, A",
        "'', ''",
        "abc def, fed cba",
        "A!b, B!a",
        "A1, 1A"
    })
    void inversePreservesCasePositions(String input, String expected) {
        String[] transforms = {"inverse"};
        Transformer transformer = new TextTransformer(transforms);

        String result = transformer.transform(input);

        assertEquals(expected, result);
    }

    @Test
    void emptyChainPreservesInput() {
        String[] transforms = {};
        Transformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("Ab");

        assertEquals("Ab", result);
    }

    @Test
    void combinesUpperAndInverse() {
        String[] transforms = {"upper", "inverse"};
        Transformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("hello");

        assertEquals("OLLEH", result);
    }

    @Test
    void appliesInverseTwice() {
        String[] transforms = {"inverse", "inverse"};
        Transformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("MirEk");

        assertEquals("MirEk", result);
    }

    @Test
    void rejectsMissingName() {
        String[] transforms = {null};

        assertThrows(IllegalArgumentException.class, () -> {
            new TextTransformer(transforms);
        });
    }
}
