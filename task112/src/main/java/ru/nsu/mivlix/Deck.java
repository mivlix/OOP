package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Перемешанные карты из одной или нескольких стандартных колод. */
public class Deck {
    private final List<Card> cards = new ArrayList<>();

    /** Создаёт и перемешивает заданное число колод по 52 карты. */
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

    /** Снимает верхнюю карту и возвращает её. */
    public Card drawCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("В колоде закончились карты");
        }

        return cards.removeLast();
    }

    public int getRemainingCardsCount() {
        return cards.size();
    }
}
