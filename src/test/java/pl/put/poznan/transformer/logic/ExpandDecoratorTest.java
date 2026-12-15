package pl.put.poznan.transformer.logic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExpandDecoratorTest {

    private final TextTransformer transformer =
            new TextTransformer(new String[]{"expand"});

    @Test
    void expandShortcuts() {
        assertEquals("profesor doktor na przykład i tym podobne",
                transformer.transform("prof. dr np. itd."));
    }

    @Test
    void preserveCase() {
        assertEquals("Pan Profesor",
                transformer.transform("Pan Prof."));

        assertEquals("Na przykład",
                transformer.transform("Np."));
    }

    @Test
    void upperCase() {
        assertEquals("DOKTOR NA PRZYKŁAD",
                transformer.transform("DR NP."));
    }

    @Test
    void noChanges() {
        assertEquals("droga profil",
                transformer.transform("droga profil"));
    }
}