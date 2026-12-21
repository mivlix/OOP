package ru.nsu.mivlix;

/** Участник игры с собственной рукой. */
public abstract class Participant {
    private final String name;
    private Hand hand = new Hand();

    protected Participant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void startNewRound() {
        hand = new Hand();
    }
}
