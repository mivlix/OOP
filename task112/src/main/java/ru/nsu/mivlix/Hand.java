package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

/** Карты одного участника в порядке получения. */
public class Hand {
    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public List<Card> getCards() {
        return List.copyOf(cards);
    }

    /** Возвращает сумму тех же значений, которые показаны на картах. */
    public int getScore() {
        return getEffectiveCardValues().stream().mapToInt(Integer::intValue).sum();
    }

    public boolean isBlackjack() {
        return cards.size() == 2 && getScore() == 21;
    }

    public boolean isBust() {
        return getScore() > 21;
    }

    /** Показывает стоимость карты с учётом остальных карт руки. */
    public String formatCardAt(int index) {
        List<Integer> values = getEffectiveCardValues();
        return cards.get(index).format(values.get(index));
    }

    private List<Integer> getEffectiveCardValues() {
        List<Integer> values = new ArrayList<>();
        int total = 0;
        int lastAceIndex = -1;

        for (Card card : cards) {
            if (card.rank() == Rank.ACE) {
                values.add(1);
                total += 1;
                lastAceIndex = values.size() - 1;
            } else {
                int value = card.rank().getValue();
                values.add(value);
                total += value;
            }
        }

        // Два туза по 11 уже дали бы перебор, поэтому повысить можно только один.
        if (lastAceIndex >= 0 && total + 10 <= 21) {
            values.set(lastAceIndex, 11);
        }

        return values;
    }

    @Override
    public String toString() {
        List<Integer> values = getEffectiveCardValues();
        StringJoiner joiner = new StringJoiner(", ", "[", "]");

        for (int i = 0; i < cards.size(); i++) {
            joiner.add(cards.get(i).format(values.get(i)));
        }

        return joiner.toString();
    }
}
