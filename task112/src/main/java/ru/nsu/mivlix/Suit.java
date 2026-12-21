package ru.nsu.mivlix;

/** Масть карты и её название для вывода в консоль. */
public enum Suit {
    SPADES("пик"),
    HEARTS("червей"),
    DIAMONDS("бубен"),
    CLUBS("треф");

    private final String displayName;

    Suit(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
