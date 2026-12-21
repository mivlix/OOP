package ru.nsu.mivlix;

/** Пункт списка задач с флажком выполнения. */
public final class Task extends Element {
    /**
     * Создаёт задачу.
     *
     * @param completed установлен ли флажок
     * @param parts текст задачи
     */
    public Task(boolean completed, Object... parts) {
        super((completed ? "- [x] " : "- [ ] ") + Inline.singleLine(Inline.join(parts)));
    }
}
