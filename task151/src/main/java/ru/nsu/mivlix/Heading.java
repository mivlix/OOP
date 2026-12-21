package ru.nsu.mivlix;

/** Заголовок Markdown одного из шести уровней. */
public final class Heading extends Element {
    /**
     * Создаёт заголовок с префиксом из решёток.
     *
     * @param level уровень от 1 до 6
     * @param parts части заголовка
     */
    public Heading(int level, Object... parts) {
        super(prefix(level) + Inline.singleLine(Inline.join(parts)));
    }

    private static String prefix(int level) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень заголовка должен быть от 1 до 6");
        }
        return "#".repeat(level) + " ";
    }
}
