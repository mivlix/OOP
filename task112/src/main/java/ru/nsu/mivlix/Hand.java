package ru.nsu.mivlix;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

/** Карты одного участника в порядке получения. */
public class Hand {
    private final List<Card> cards = new ArrayList<>();

    /** Создаёт пустую руку. */
    public Hand() {
    }

    /**
     * Кладёт карту в конец руки.
     *
     * @param card полученная карта
     */
    public void addCard(Card card) {
        cards.add(card);
    }

    /**
     * Возвращает снимок руки в порядке раздачи.
     *
     * @return неизменяемый список карт
     */
    public List<Card> getCards() {
        return List.copyOf(cards);
    }

    /**
     * Возвращает сумму тех же значений, которые показаны на картах.
     *
     * @return сумма очков с учётом стоимости тузов
     */
    public int getScore() {
        return getEffectiveCardValues().stream().mapToInt(Integer::intValue).sum();
    }

    /**
     * Проверяет начальную комбинацию.
     *
     * @return true, если две карты дают 21 очко
     */
    public boolean isBlackjack() {
        return cards.size() == 2 && getScore() == 21;
    }

    /**
     * Проверяет перебор.
     *
     * @return true, если сумма очков больше 21
     */
    public boolean isBust() {
        return getScore() > 21;
    }

    /**
     * Показывает стоимость карты с учётом остальных карт руки.
     *
     * @param index индекс карты, начиная с нуля
     * @return название и текущее число очков
     */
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
