package ru.nsu.mivlix;

import java.util.Objects;

/**
 * Неизменяемый фрагмент Markdown. Элементы равны, если совпадают тип и разметка.
 */
public abstract class Element {
    private final String markdown;

    /**
     * Сохраняет готовую разметку без повторного экранирования.
     *
     * @param markdown сериализованное содержимое
     */
    protected Element(String markdown) {
        this.markdown = Objects.requireNonNull(markdown);
    }

    /**
     * Сериализует элемент без добавления перевода строки.
     *
     * @return разметка Markdown
     */
    public final String toMarkdown() {
        return markdown;
    }

    @Override
    public final String toString() {
        return markdown;
    }

    @Override
    public final boolean equals(Object other) {
        return this == other || other instanceof Element element
                && getClass() == element.getClass() && markdown.equals(element.markdown);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(getClass(), markdown);
    }
}
