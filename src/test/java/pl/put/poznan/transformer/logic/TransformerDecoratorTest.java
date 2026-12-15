package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.decorators.UpperDecorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransformerDecoratorTest {
    @Test
    void upperRunsAfterAddingWord() {
        Transformer addWord = text -> text + " world";
        Transformer upper = new UpperDecorator(addWord);

        String result = upper.transform("Hello");

        assertEquals("HELLO WORLD", result);
    }

    @Test
    void selectsUpperByName() {
        String[] transforms = {"upper"};
        Transformer transformer = new TextTransformer(transforms);

        String result = transformer.transform("Hello");

        assertEquals("HELLO", result);
    }
}
