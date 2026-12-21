package ru.nsu.mivlix;

import java.io.PrintStream;
import java.util.Scanner;

/** Читает решения игрока и показывает состояние партии. */
public class ConsoleUi {
    private final Scanner scanner;
    private final PrintStream out;

    /**
     * Использует указанные потоки для общения с игроком.
     *
     * @param scanner источник команд игрока
     * @param out поток для вывода сообщений
     */
    public ConsoleUi(Scanner scanner, PrintStream out) {
        this.scanner = scanner;
        this.out = out;
    }

    void printWelcome() {
        out.println("Добро пожаловать в Блэкджек!");
    }

    void printRoundNumber(int roundNumber) {
        out.println();
        out.println("Раунд " + roundNumber);
    }

    void showInitialHands(Hand player, Hand dealer) {
        out.println("Дилер раздал карты");
        showHands(player, dealer, true);
    }

    void showBlackjack(boolean player, boolean dealer) {
        if (player && dealer) {
            out.println("Блэкджек у обоих!");
        } else {
            out.println(player ? "У вас блэкджек!" : "У дилера блэкджек!");
        }
    }

    boolean askPlayerAction() {
        out.println("Ваш ход");
        out.println("-------");
        return ask("Введите 1, чтобы взять карту, и 0, чтобы остановиться.");
    }

    boolean askContinue() {
        return ask("Сыграть ещё раунд? Введите 1 — да, 0 — нет.");
    }

    private boolean ask(String prompt) {
        out.println(prompt);
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
            if (input.equals("1") || input.equals("0")) {
                return input.equals("1");
            }
            out.println("Некорректный ввод. Введите 1 или 0.");
        }
        return false;
    }

    void showPlayerDrawn(Hand player, Hand dealer) {
        out.println("Вы открыли карту " + player.formatCardAt(player.getCards().size() - 1));
        showHands(player, dealer, true);
    }

    void printDealerTurn() {
        out.println("Ход дилера");
        out.println("-------");
    }

    void showDealerRevealed(Hand player, Hand dealer) {
        out.println("Дилер открывает закрытую карту " + dealer.formatCardAt(1));
        showAllHands(player, dealer);
    }

    void showDealerDrawn(Hand player, Hand dealer) {
        out.println("Дилер открывает карту " + dealer.formatCardAt(dealer.getCards().size() - 1));
        showAllHands(player, dealer);
    }

    void showAllHands(Hand player, Hand dealer) {
        showHands(player, dealer, false);
    }

    private void showHands(Hand player, Hand dealer, boolean hidden) {
        out.println("Ваши карты: " + player + " > " + player.getScore());
        if (hidden) {
            out.println("Карты дилера: [" + dealer.getCards().getFirst() + ", <закрытая карта>]");
        } else {
            out.println("Карты дилера: " + dealer + " > " + dealer.getScore());
        }
    }

    void showRoundResult(RoundResult result) {
        out.println(switch (result) {
            case PLAYER_WIN -> "Вы выиграли раунд!";
            case DEALER_WIN -> "Дилер выиграл раунд.";
            case DRAW -> "Ничья!";
        });
    }

    void printScore(int playerWins, int dealerWins, int draws) {
        String leader = " поровну";
        if (playerWins > dealerWins) {
            leader = " в вашу пользу";
        } else if (dealerWins > playerWins) {
            leader = " в пользу дилера";
        }
        out.printf("Счёт %d:%d%s. Ничьих: %d.%n", playerWins, dealerWins, leader, draws);
    }

    void printGoodbye() {
        out.println("Спасибо за игру!");
    }
}
