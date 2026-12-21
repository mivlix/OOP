package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Документ из блоков, разделённых пустой строкой. */
public final class Document extends Element {
    private Document(List<String> blocks) {
        super(String.join("\n\n", blocks));
    }

    /** Последовательно собирает блоки документа. */
    public static final class Builder {
        private final List<String> blocks = new ArrayList<>();

        /** Начинает пустой документ. */
        public Builder() {
        }

        /**
         * Добавляет заголовок, абзац или другой элемент.
         *
         * @param block очередной блок
         * @return текущий построитель
         */
        public Builder add(Element block) {
            blocks.add(Objects.requireNonNull(block).toMarkdown());
            return this;
        }

        /**
         * Сохраняет текущее содержимое документа.
         *
         * @return независимый документ
         */
        public Document build() {
            return new Document(blocks);
        }
    }
}
