package ru.nsu.mivlix;

import java.util.Objects;

/** Игральная карта с фиксированными достоинством и мастью. */
public record Card(Rank rank, Suit suit) {

    /** Проверяет, что указаны обе характеристики карты. */
    public Card {
        Objects.requireNonNull(rank, "Достоинство карты не может быть null");
        Objects.requireNonNull(suit, "Масть карты не может быть null");
    }

    /** Возвращает название карты с её стоимостью в руке. */
    public String format(int points) {
        return rank.getDisplayName() + " " + suit.getDisplayName()
                + " (" + points + ")";
    }

    @Override
    public String toString() {
        return format(rank.getValue());
    }
}
