package pl.put.poznan.transformer.logic;

/** Dodaje kolejną operację do łańcucha transformacji. */
public abstract class TransformerDecorator implements Transformer {
    private final Transformer wrapped;

    /** @param wrapped poprzednia transformacja w łańcuchu */
    protected TransformerDecorator(Transformer wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public final String transform(String text) {
        return apply(wrapped.transform(text));
    }

    /**
     * Wykonuje operację zdefiniowaną przez konkretny dekorator.
     *
     * @param text wynik poprzedniej transformacji
     * @return tekst po wykonaniu bieżącej operacji
     */
    protected abstract String apply(String text);
}
