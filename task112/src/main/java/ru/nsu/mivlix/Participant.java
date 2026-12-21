package ru.nsu.mivlix;

/** Участник игры с собственной рукой. */
public abstract class Participant {
    private final String name;
    private Hand hand = new Hand();

    /**
     * Создаёт участника игры.
     *
     * @param name имя участника
     */
    protected Participant(String name) {
        this.name = name;
    }

    /**
     * Возвращает имя участника.
     *
     * @return имя, заданное при создании
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает карты текущего раунда.
     *
     * @return рука участника
     */
    public Hand getHand() {
        return hand;
    }

    /** Заменяет карты прошлого раунда пустой рукой. */
    public void startNewRound() {
        hand = new Hand();
    }
}
