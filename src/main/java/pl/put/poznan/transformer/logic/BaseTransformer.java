package pl.put.poznan.transformer.logic;

/** Rozpoczyna łańcuch transformacji i zwraca tekst bez zmian. */
public final class BaseTransformer implements Transformer {
    @Override
    public String transform(String text) {
        return text;
    }
}
