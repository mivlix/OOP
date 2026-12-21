package ru.nsu.mivlix;

import java.util.Objects;

/** Цитата с префиксом на каждой строке, включая пустые и вложенные строки. */
public final class Quote extends Element {
    /**
     * Цитирует обычный текст.
     *
     * @param text исходные строки
     */
    public Quote(String text) {
        this(new Text(text));
    }

    /**
     * Цитирует элемент целиком.
     *
     * @param element текст, документ или вложенная цитата
     */
    public Quote(Element element) {
        super("> " + Objects.requireNonNull(element).toMarkdown().replaceAll("\\R", "\n> "));
    }
}
