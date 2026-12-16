package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;
import pl.put.poznan.transformer.logic.decorators.RemoveDuplicatesDecorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemoveDuplicatesDecoratorTest {

    @Test
    void shouldHandleEmptyString() {
        Transformer decorator = new RemoveDuplicatesDecorator(text -> text);
        assertEquals("", decorator.transform(""));
    }

    @Test
    void shouldKeepTextWithoutDuplicatesUnchanged() {
        Transformer decorator = new RemoveDuplicatesDecorator(text -> text);
        assertEquals("ala ma kota", decorator.transform("ala ma kota"));
    }

    @Test
    void shouldRemoveConsecutiveDuplicateWords() {
        Transformer decorator = new RemoveDuplicatesDecorator(text -> text);
        assertEquals("ala ma kota", decorator.transform("ala ma ma kota"));
    }

    @Test
    void shouldHandleMultipleDuplicateGroups() {
        Transformer decorator = new RemoveDuplicatesDecorator(text -> text);
        assertEquals("raz dwa trzy", decorator.transform("raz raz dwa dwa dwa trzy"));
    }
}
