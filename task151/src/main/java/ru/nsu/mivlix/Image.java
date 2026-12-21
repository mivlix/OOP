package ru.nsu.mivlix;

/** Изображение с альтернативным текстом. */
public final class Image extends Inline {
    /**
     * Создаёт разметку изображения.
     *
     * @param alt описание изображения
     * @param url адрес файла
     */
    public Image(String alt, String url) {
        super("![" + Text.escape(singleLine(alt)) + "](" + destination(url) + ")");
    }
}
