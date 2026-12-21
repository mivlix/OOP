package ru.nsu.mivlix;

/** Масть карты и её название для вывода в консоль. */
public enum Suit {
    /** Пики. */
    SPADES("пик"),
    /** Червы. */
    HEARTS("червей"),
    /** Бубны. */
    DIAMONDS("бубен"),
    /** Трефы. */
    CLUBS("треф");

    private final String displayName;

    Suit(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Возвращает название для консоли.
     *
     * @return название на русском языке
     */
    public String getDisplayName() {
        return displayName;
    }
}
