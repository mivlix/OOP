package ru.nsu.mivlix;

/** Дилер берёт карты, пока у него меньше 17 очков. */
public class Dealer extends Participant {
    public Dealer() {
        super("Дилер");
    }

    public boolean mustHit() {
        return getHand().getScore() < 17;
    }

    /** Берёт карту из колоды и добавляет её к руке дилера. */
    public Card hit(Deck deck) {
        Card card = deck.drawCard();
        getHand().addCard(card);
        return card;
    }
}
