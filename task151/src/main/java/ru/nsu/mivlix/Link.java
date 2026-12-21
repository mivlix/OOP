package ru.nsu.mivlix;

/** Гиперссылка с обычной или форматированной подписью. */
public final class Link extends Inline {
    /**
     * Создаёт ссылку.
     *
     * @param label подпись ссылки
     * @param url адрес назначения
     */
    public Link(Object label, String url) {
        super("[" + singleLine(render(label)) + "](" + destination(url) + ")");
    }
}
