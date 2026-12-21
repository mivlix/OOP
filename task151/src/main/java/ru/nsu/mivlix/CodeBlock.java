package ru.nsu.mivlix;

import java.util.regex.Pattern;

/** Блок кода с необязательным указанием языка. */
public final class CodeBlock extends Element {
    private static final Pattern BACKTICKS = Pattern.compile("`+");

    /**
     * Создаёт блок без указания языка.
     *
     * @param code исходный текст программы
     */
    public CodeBlock(String code) {
        this("", code);
    }

    /**
     * Сохраняет отступы и пустые строки исходного текста.
     *
     * @param language метка языка, например java
     * @param code исходный текст программы
     */
    public CodeBlock(String language, String code) {
        super(format(language, code));
    }

    static String fence(String code, int minimum) {
        int longest = BACKTICKS.matcher(code).results()
                .mapToInt(match -> match.end() - match.start()).max().orElse(0);
        return "`".repeat(Math.max(minimum, longest + 1));
    }

    private static String format(String language, String code) {
        if (!language.matches("[a-zA-Z0-9_+#.-]*")) {
            throw new IllegalArgumentException("Некорректная метка языка");
        }
        String fence = fence(code, 3);
        String end = code.isEmpty() || code.endsWith("\n") ? "" : "\n";
        return fence + language + "\n" + code + end + fence;
    }
}
