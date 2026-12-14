package pl.put.poznan.transformer.logic;

/** Wspólny interfejs dla transformacji tekstu. */
public interface Transformer {
    /**
     * Przetwarza podany tekst.
     *
     * @param text tekst wejściowy
     * @return wynik transformacji
     */
    String transform(String text);
}
