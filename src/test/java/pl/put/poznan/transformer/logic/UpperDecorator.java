package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.decorators.UpperDecorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UpperDecoratorTest {

    @Test
    void shouldConvertTextToUpperCase() {
        Transformer decorator = new UpperDecorator(text -> text);
        assertEquals("HELLO WORLD", decorator.transform("HeLLo WoRLD"));
    }

    @Test
    void shouldKeepAlreadyUpperCaseTextUnchanged() {
        Transformer decorator = new UpperDecorator(text -> text);
        assertEquals("ALREADY UPPER", decorator.transform("ALREADY UPPER"));
    }

    @Test
    void shouldPreserveDigitsAndPunctuation() {
        Transformer decorator = new UpperDecorator(text -> text);
        assertEquals("ABC 123, XYZ!?", decorator.transform("abc 123, xyz!?"));
    }

    @Test
    void shouldHandlePolishDiacritics() {
        Transformer decorator = new UpperDecorator(text -> text);
        assertEquals("ŻÓŁĆ GĘŚLĄ JAŹŃ", decorator.transform("żółć gęślą jaźń"));
    }

    @Test
    void shouldHandleEmptyString() {
        Transformer decorator = new UpperDecorator(text -> text);
        assertEquals("", decorator.transform(""));
    }
}
