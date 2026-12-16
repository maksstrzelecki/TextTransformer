package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.decorators.CapitalizeDecorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CapitalizeDecoratorTest {

    @Test
    void shouldCapitalizeFirstLetterAndPreserveInnerCase() {
        Transformer decorator = new CapitalizeDecorator(text -> text);
        assertEquals("AndVms", decorator.transform("andVms"));
    }

    @Test
    void shouldCapitalizeMultipleWordsAndPreserveInnerCase() {
        Transformer decorator = new CapitalizeDecorator(text -> text);
        assertEquals("AndVms SecondWord IPhone", decorator.transform("andVms secondWord iPhone"));
    }

    @Test
    void shouldHandleSingleCharacters() {
        Transformer decorator = new CapitalizeDecorator(text -> text);
        assertEquals("A B", decorator.transform("a b"));
    }

    @Test
    void shouldKeepAlreadyCapitalizedStart() {
        Transformer decorator = new CapitalizeDecorator(text -> text);
        assertEquals("Already Capitalized", decorator.transform("Already Capitalized"));
    }

    @Test
    void shouldHandleEmptyString() {
        Transformer decorator = new CapitalizeDecorator(text -> text);
        assertEquals("", decorator.transform(""));
    }
}
