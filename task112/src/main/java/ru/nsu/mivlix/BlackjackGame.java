package ru.nsu.mivlix;

import java.util.Scanner;
import java.util.function.Supplier;

/** Консольная игра с общим счётом за несколько раундов. */
public class BlackjackGame {
    private static final int NUMBER_OF_DECKS = 1;

    private final ConsoleUi ui;
    private final Supplier<Deck> decks;
    private final Player player = new Player();
    private final Dealer dealer = new Dealer();

    BlackjackGame(ConsoleUi ui, Supplier<Deck> decks) {
        this.ui = ui;
        this.decks = decks;
    }

    /**
     * Запускает игру со стандартными потоками ввода и вывода.
     *
     * @param args аргументы командной строки, не используются
     */
    public static void main(String[] args) {
        ConsoleUi ui = new ConsoleUi(new Scanner(System.in), System.out);
        new BlackjackGame(ui, () -> new Deck(NUMBER_OF_DECKS)).start();
    }

    /** Ведёт счёт до отказа игрока от следующего раунда. */
    public void start() {
        ui.printWelcome();
        int roundNumber = 1;
        int playerWins = 0;
        int dealerWins = 0;
        int draws = 0;
        do {
            ui.printRoundNumber(roundNumber++);
            Round round = new Round(player, dealer, ui, decks.get());
            switch (round.play()) {
                case PLAYER_WIN -> playerWins++;
                case DEALER_WIN -> dealerWins++;
                default -> draws++;
            }
            ui.printScore(playerWins, dealerWins, draws);
        } while (ui.askContinue());
        ui.printGoodbye();
    }
}
