package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

/** Таблица GitHub Flavored Markdown. Первая строка содержит заголовки столбцов. */
public final class Table extends Element {
    /** Варианты выравнивания ячейки. */
    public enum Alignment {
        /** По левому краю. */
        LEFT,
        /** По правому краю. */
        RIGHT,
        /** По центру. */
        CENTER
    }

    /** Выравнивание по левому краю (по умолчанию). */
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    /** Выравнивание по правому краю. */
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;
    /** Выравнивание по центру. */
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;

    private Table(List<List<String>> rows, List<Alignment> alignments) {
        super(format(rows, alignments));
    }

    private static String format(List<List<String>> rows, List<Alignment> alignments) {
        StringJoiner result = new StringJoiner("\n");
        result.add(row(rows.getFirst()));
        result.add(separator(rows.getFirst(), alignments));
        for (int i = 1; i < rows.size(); i++) {
            result.add(row(rows.get(i)));
        }
        return result.toString();
    }

    private static String row(List<String> cells) {
        return "| " + String.join(" | ", cells) + " |";
    }

    private static String separator(List<String> headers, List<Alignment> alignments) {
        StringBuilder line = new StringBuilder("|");
        for (int i = 0; i < headers.size(); i++) {
            int width = Math.max(3, headers.get(i).length());
            Alignment alignment = alignments.isEmpty() ? ALIGN_LEFT : alignments.get(i);
            line.append(alignment == ALIGN_CENTER ? ':' : ' ');
            line.append("-".repeat(width));
            line.append(alignment == ALIGN_LEFT ? ' ' : ':');
            line.append('|');
        }
        return line.toString();
    }

    /** Настраивает таблицу и проверяет её размеры при добавлении строк. */
    public static final class Builder {
        private final List<List<String>> rows = new ArrayList<>();
        private List<Alignment> alignments = List.of();
        private int rowLimit = Integer.MAX_VALUE;

        /** Создаёт построитель без ограничения числа строк. */
        public Builder() {
        }

        /**
         * Задаёт выравнивание по одному значению на столбец.
         *
         * @param values выравнивания или пустой массив для настроек по умолчанию
         * @return текущий построитель
         */
        public Builder withAlignments(Alignment... values) {
            if (values.length > 0 && !rows.isEmpty() && values.length != rows.getFirst().size()) {
                throw new IllegalArgumentException("Число выравниваний не совпадает с шириной");
            }
            alignments = List.of(values);
            return this;
        }

        /**
         * Ограничивает число строк, включая заголовок и исключая разделитель.
         *
         * @param limit положительное число не меньше числа уже добавленных строк
         * @return текущий построитель
         */
        public Builder withRowLimit(int limit) {
            if (limit < 1 || limit < rows.size()) {
                throw new IllegalArgumentException("Недопустимый лимит строк");
            }
            rowLimit = limit;
            return this;
        }

        /**
         * Добавляет заголовок или строку данных. Строки должны иметь одинаковую ширину.
         *
         * @param cells текст, числа или строчные элементы
         * @return текущий построитель
         * @throws IllegalStateException если достигнут лимит строк
         * @throws IllegalArgumentException если ширина строки некорректна
         */
        public Builder addRow(Object... cells) {
            if (rows.size() >= rowLimit) {
                throw new IllegalStateException("Достигнут лимит строк");
            }
            int width = rows.isEmpty() ? alignments.size() : rows.getFirst().size();
            if (cells.length == 0 || width != 0 && cells.length != width) {
                throw new IllegalArgumentException("Неверное число ячеек в строке");
            }
            rows.add(Arrays.stream(cells).map(Builder::cell).toList());
            return this;
        }

        private static String cell(Object value) {
            return Inline.render(value).replace("|", "\\|").replaceAll("\\R", "<br>");
        }

        /**
         * Формирует таблицу из накопленных строк.
         *
         * @return независимая таблица
         * @throws IllegalStateException если отсутствует заголовок
         */
        public Table build() {
            if (rows.isEmpty()) {
                throw new IllegalStateException("Нужна строка заголовков");
            }
            return new Table(rows, alignments);
        }
    }
}
