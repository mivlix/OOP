package ru.nsu.mivlix;

/** Раздача, ходы участников и определение победителя. */
public class Round {
    private final Player player;
    private final Dealer dealer;
    private final ConsoleUi ui;
    private final Deck deck;

    /**
     * Создаёт раунд с заданной колодой и участниками.
     *
     * @param player участник, который выбирает ход
     * @param dealer дилер с фиксированной стратегией
     * @param ui консоль игры
     * @param deck колода для раздачи
     */
    public Round(Player player, Dealer dealer, ConsoleUi ui, Deck deck) {
        this.player = player;
        this.dealer = dealer;
        this.ui = ui;
        this.deck = deck;
    }

    /**
     * Проводит раунд и возвращает его результат для общего счёта.
     *
     * @return исход раунда
     */
    public RoundResult play() {
        player.startNewRound();
        dealer.startNewRound();

        for (int i = 0; i < 2; i++) {
            player.getHand().addCard(deck.drawCard());
            dealer.getHand().addCard(deck.drawCard());
        }

        ui.showInitialHands(player.getHand(), dealer.getHand());

        boolean playerBlackjack = player.getHand().isBlackjack();
        boolean dealerBlackjack = dealer.getHand().isBlackjack();

        // Проверяем блэкджек сразу после первоначальной раздачи.
        if (playerBlackjack || dealerBlackjack) {
            ui.showBlackjack(playerBlackjack, dealerBlackjack);
            ui.showAllHands(player.getHand(), dealer.getHand());

            if (playerBlackjack && dealerBlackjack) {
                return finish(RoundResult.DRAW);
            }
            if (playerBlackjack) {
                return finish(RoundResult.PLAYER_WIN);
            }
            return finish(RoundResult.DEALER_WIN);
        }

        // Ход игрока.
        while (player.getHand().getScore() < 21 && ui.askPlayerAction()) {
            Card card = deck.drawCard();
            player.getHand().addCard(card);

            ui.showPlayerDrawn(player.getHand(), dealer.getHand());

            if (player.getHand().isBust()) {
                ui.showAllHands(player.getHand(), dealer.getHand());
                return finish(RoundResult.DEALER_WIN);
            }
        }

        // Ход дилера.
        ui.printDealerTurn();
        ui.showDealerRevealed(player.getHand(), dealer.getHand());

        while (dealer.mustHit()) {
            dealer.hit(deck);
            ui.showDealerDrawn(player.getHand(), dealer.getHand());
        }

        // Определяем победителя.
        if (dealer.getHand().isBust()) {
            return finish(RoundResult.PLAYER_WIN);
        }

        int playerScore = player.getHand().getScore();
        int dealerScore = dealer.getHand().getScore();

        if (playerScore > dealerScore) {
            return finish(RoundResult.PLAYER_WIN);
        }
        if (playerScore < dealerScore) {
            return finish(RoundResult.DEALER_WIN);
        }

        return finish(RoundResult.DRAW);
    }

    private RoundResult finish(RoundResult result) {
        ui.showRoundResult(result);
        return result;
    }
}
