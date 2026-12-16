package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.decorators.LowerDecorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LowerDecoratorTest {

    @Test
    void shouldConvertTextToLowerCase() {
        Transformer decorator = new LowerDecorator(text -> text);
        assertEquals("hello world", decorator.transform("HeLLo WoRLD"));
    }

    @Test
    void shouldKeepAlreadyLowerCaseTextUnchanged() {
        Transformer decorator = new LowerDecorator(text -> text);
        assertEquals("already lower", decorator.transform("already lower"));
    }

    @Test
    void shouldPreserveDigitsAndPunctuation() {
        Transformer decorator = new LowerDecorator(text -> text);
        assertEquals("abc 123, xyz!?", decorator.transform("ABC 123, XYZ!?"));
    }

    @Test
    void shouldHandlePolishDiacritics() {
        Transformer decorator = new LowerDecorator(text -> text);
        assertEquals("żółć gęślą jaźń", decorator.transform("ŻÓŁĆ GĘŚLĄ JAŹŃ"));
    }

    @Test
    void shouldHandleEmptyString() {
        Transformer decorator = new LowerDecorator(text -> text);
        assertEquals("", decorator.transform(""));
    }
}
