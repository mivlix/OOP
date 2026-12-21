package ru.nsu.mivlix;

/** Дилер берёт карты, пока у него меньше 17 очков. */
public class Dealer extends Participant {
    /** Создаёт дилера с пустой рукой. */
    public Dealer() {
        super("Дилер");
    }

    /**
     * Определяет обязательный ход дилера.
     *
     * @return true, если сумма меньше 17
     */
    public boolean mustHit() {
        return getHand().getScore() < 17;
    }

    /**
     * Берёт карту из колоды и добавляет её к руке дилера.
     *
     * @param deck колода текущего раунда
     * @return открытая карта
     */
    public Card hit(Deck deck) {
        Card card = deck.drawCard();
        getHand().addCard(card);
        return card;
    }
}
