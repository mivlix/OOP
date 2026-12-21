package ru.nsu.mivlix;

import java.util.regex.Pattern;

/** Обычный текст с возможностью вставлять другие строчные элементы. */
public final class Text extends Inline {
    private static final Pattern BLOCK_PREFIX = Pattern.compile(
            "(?m)^( {0,3})(#{1,6}(?=\\h|$)|[-+](?=\\h|$)|-{2,}\\h*$|=+\\h*$)");
    private static final Pattern ORDERED_ITEM = Pattern.compile(
            "(?m)^( {0,3}[0-9]{1,9})([.)])(?=\\h|$)");

    /**
     * Соединяет части без дополнительных пробелов.
     *
     * @param parts текст, числа и встроенные элементы
     */
    public Text(Object... parts) {
        super(join(parts));
    }

    static String escape(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            if ("\\`*_[]~<>".indexOf(current) >= 0) {
                result.append('\\');
            }
            result.append(current);
        }
        String plain = BLOCK_PREFIX.matcher(result).replaceAll("$1\\\\$2");
        return ORDERED_ITEM.matcher(plain).replaceAll("$1\\\\$2");
    }

    private static String wrap(String marker, Object[] parts) {
        String body = join(parts);
        if (body.isBlank()) {
            throw new IllegalArgumentException("Выделяемый текст не может быть пустым");
        }
        int start = body.length() - body.stripLeading().length();
        int end = body.stripTrailing().length();
        return body.substring(0, start) + marker + body.substring(start, end)
                + marker + body.substring(end);
    }

    /** Полужирный текст. */
    public static final class Bold extends Inline {
        /**
         * Выделяет фрагмент парными звёздочками.
         *
         * @param parts содержимое выделения
         */
        public Bold(Object... parts) {
            super(wrap("**", parts));
        }
    }

    /** Курсив. */
    public static final class Italic extends Inline {
        /**
         * Выделяет фрагмент курсивом.
         *
         * @param parts содержимое выделения
         */
        public Italic(Object... parts) {
            super(wrap("*", parts));
        }
    }

    /** Зачёркивание в формате GitHub Flavored Markdown. */
    public static final class Strike extends Inline {
        /**
         * Зачёркивает фрагмент.
         *
         * @param parts содержимое выделения
         */
        public Strike(Object... parts) {
            super(wrap("~~", parts));
        }
    }

    /** Однострочный код без экранирования содержимого. */
    public static final class Code extends Inline {
        /**
         * Подбирает разделитель длиннее любой серии обратных кавычек внутри.
         *
         * @param code непустая строка кода
         */
        public Code(String code) {
            super(format(singleLine(code)));
        }

        private static String format(String code) {
            if (code.isEmpty()) {
                throw new IllegalArgumentException("Нужна непустая строка кода");
            }
            String fence = CodeBlock.fence(code, 1);
            boolean needsPadding = code.startsWith("`") || code.endsWith("`")
                    || code.startsWith(" ") && code.endsWith(" ") && !code.isBlank();
            String padding = needsPadding ? " " : "";
            return fence + padding + code + padding + fence;
        }
    }
}
