package ru.nsu.mivlix;

import java.util.Objects;

/**
 * Игральная карта с фиксированными достоинством и мастью.
 *
 * @param rank достоинство карты
 * @param suit масть карты
 */
public record Card(Rank rank, Suit suit) {

    /** Проверяет, что указаны обе характеристики карты. */
    public Card {
        Objects.requireNonNull(rank, "Достоинство карты не может быть null");
        Objects.requireNonNull(suit, "Масть карты не может быть null");
    }

    /**
     * Возвращает название карты с её стоимостью в руке.
     *
     * @param points число очков за карту
     * @return название карты и очки в скобках
     */
    public String format(int points) {
        return rank.getDisplayName() + " " + suit.getDisplayName()
                + " (" + points + ")";
    }

    @Override
    public String toString() {
        return format(rank.getValue());
    }
}
