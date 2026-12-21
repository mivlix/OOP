package ru.nsu.mivlix;

/** Достоинство карты и её стоимость до пересчёта тузов. */
public enum Rank {
    /** Двойка. */
    TWO("Двойка", 2),
    /** Тройка. */
    THREE("Тройка", 3),
    /** Четвёрка. */
    FOUR("Четвёрка", 4),
    /** Пятёрка. */
    FIVE("Пятёрка", 5),
    /** Шестёрка. */
    SIX("Шестёрка", 6),
    /** Семёрка. */
    SEVEN("Семёрка", 7),
    /** Восьмёрка. */
    EIGHT("Восьмёрка", 8),
    /** Девятка. */
    NINE("Девятка", 9),
    /** Десятка. */
    TEN("Десятка", 10),
    /** Валет. */
    JACK("Валет", 10),
    /** Дама. */
    QUEEN("Дама", 10),
    /** Король. */
    KING("Король", 10),
    /** Туз. */
    ACE("Туз", 11);

    private final String displayName;
    private final int value;

    Rank(String displayName, int value) {
        this.displayName = displayName;
        this.value = value;
    }

    /**
     * Возвращает название для консоли.
     *
     * @return название на русском языке
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Возвращает базовую стоимость карты.
     *
     * @return число очков до пересчёта тузов
     */
    public int getValue() {
        return value;
    }
}
