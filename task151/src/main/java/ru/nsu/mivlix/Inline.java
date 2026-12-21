package ru.nsu.mivlix;

import java.util.Objects;

/** Встроенный элемент, допустимый в тексте, заголовке или ячейке. */
public abstract class Inline extends Element {
    /**
     * Принимает готовую строчную разметку.
     *
     * @param markdown содержимое элемента
     */
    protected Inline(String markdown) {
        super(markdown);
    }

    static String join(Object... parts) {
        StringBuilder result = new StringBuilder();
        for (Object part : parts) {
            result.append(render(part));
        }
        return result.toString();
    }

    static String render(Object value) {
        Objects.requireNonNull(value, "Пустая ссылка вместо текста");
        if (value instanceof Inline inline) {
            return inline.toMarkdown();
        }
        if (value instanceof Element) {
            throw new IllegalArgumentException("Здесь нужен встроенный элемент");
        }
        return Text.escape(value.toString());
    }

    static String singleLine(String text) {
        if (text.contains("\n") || text.contains("\r")) {
            throw new IllegalArgumentException("Ожидалась одна строка");
        }
        return text;
    }

    static String destination(String url) {
        return singleLine(url).replace(" ", "%20").replace("(", "%28").replace(")", "%29")
                .replace("<", "%3C").replace(">", "%3E").replace("\\", "%5C");
    }
}
