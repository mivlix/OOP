package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

/** Нумерованный или маркированный список с поддержкой вложенности. */
public final class MarkdownList extends Element {
    private MarkdownList(boolean ordered, List<String> items) {
        super(format(ordered, items));
    }

    private static String format(boolean ordered, List<String> items) {
        StringJoiner result = new StringJoiner("\n");
        for (int i = 0; i < items.size(); i++) {
            String prefix = ordered ? (i + 1) + ". " : "- ";
            String indent = " ".repeat(prefix.length());
            result.add(prefix + items.get(i).replaceAll("\\R", "\n" + indent));
        }
        return result.toString();
    }

    /** Собирает список, по умолчанию маркированный. */
    public static final class Builder {
        private final List<String> items = new ArrayList<>();
        private boolean ordered;

        /** Создаёт построитель без пунктов. */
        public Builder() {
        }

        /**
         * Включает нумерацию с единицы.
         *
         * @return текущий построитель
         */
        public Builder ordered() {
            ordered = true;
            return this;
        }

        /**
         * Добавляет пункт со строчной разметкой.
         *
         * @param parts части текста пункта
         * @return текущий построитель
         */
        public Builder addItem(Object... parts) {
            items.add(Inline.join(parts));
            return this;
        }

        /**
         * Добавляет пункт с вложенным списком.
         *
         * @param title текст пункта
         * @param nested вложенный список
         * @return текущий построитель
         */
        public Builder addItem(Object title, MarkdownList nested) {
            items.add(Inline.render(title) + "\n" + nested.toMarkdown());
            return this;
        }

        /**
         * Фиксирует порядок и разметку пунктов.
         *
         * @return независимый список
         */
        public MarkdownList build() {
            if (items.isEmpty()) {
                throw new IllegalStateException("Нужен хотя бы один пункт");
            }
            return new MarkdownList(ordered, items);
        }
    }
}
