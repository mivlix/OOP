package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Перемешанные карты из одной или нескольких стандартных колод. */
public class Deck {
    private final List<Card> cards = new ArrayList<>();

    /**
     * Создаёт и перемешивает заданное число колод по 52 карты.
     *
     * @param numberOfDecks количество колод, не меньше одной
     */
    public Deck(int numberOfDecks) {
        if (numberOfDecks < 1) {
            throw new IllegalArgumentException(
                    "Количество колод должно быть не меньше 1"
            );
        }

        for (int deck = 0; deck < numberOfDecks; deck++) {
            for (Suit suit : Suit.values()) {
                for (Rank rank : Rank.values()) {
                    cards.add(new Card(rank, suit));
                }
            }
        }

        Collections.shuffle(cards);
    }

    Deck(List<Card> drawOrder) {
        cards.addAll(drawOrder.reversed());
    }

    /**
     * Снимает верхнюю карту и возвращает её.
     *
     * @return следующая карта
     */
    public Card drawCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("В колоде закончились карты");
        }

        return cards.removeLast();
    }

    /**
     * Проверяет остаток после раздачи.
     *
     * @return число карт в колоде
     */
    public int getRemainingCardsCount() {
        return cards.size();
    }
}
