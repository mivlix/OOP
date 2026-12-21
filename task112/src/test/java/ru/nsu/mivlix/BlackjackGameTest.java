package ru.nsu.mivlix;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class BlackjackGameTest {
    private Deck deck(Rank... ranks) {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < ranks.length; i++) {
            cards.add(new Card(ranks[i], Suit.values()[i % 4]));
        }
        return new Deck(cards);
    }

    private String play(String input, Deck... rounds) {
        Queue<Deck> decks = new ArrayDeque<>(List.of(rounds));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ConsoleUi ui = new ConsoleUi(new Scanner(input), new PrintStream(output, true, UTF_8));
        new BlackjackGame(ui, decks::remove).start();
        assertTrue(decks.isEmpty());
        return output.toString(UTF_8);
    }

    @Test
    void blackjacksEndRoundImmediatelyAndScorePersists() {
        String log = play("1\n1\n0\n",
                deck(Rank.ACE, Rank.TEN, Rank.JACK, Rank.NINE),
                deck(Rank.TEN, Rank.ACE, Rank.SIX, Rank.KING),
                deck(Rank.ACE, Rank.JACK, Rank.KING, Rank.ACE));
        assertFalse(log.contains("Ваш ход"));
        assertFalse(log.contains("Ход дилера"));
        assertTrue(log.contains("Счёт 1:0 в вашу пользу"));
        assertTrue(log.contains("Раунд 3"));
        assertTrue(log.contains("Блэкджек у обоих"));
        assertTrue(log.contains("Счёт 1:1 поровну. Ничьих: 1."));
    }

    @Test
    void playerBustStopsDealerAndInvalidInputIsRetried() {
        String log = play("x\n 1 \n0\n", deck(Rank.TEN, Rank.FIVE, Rank.SIX, Rank.TWO, Rank.KING));
        assertTrue(log.contains("Некорректный ввод"));
        assertTrue(log.contains("Вы открыли карту"));
        assertFalse(log.contains("Ход дилера"));
        assertTrue(log.contains("Счёт 0:1 в пользу дилера"));
    }

    @Test
    void dealerHidesSecondCardThenDrawsUntilBust() {
        String log = play("0\n0\n", deck(Rank.TEN, Rank.ACE, Rank.NINE, Rank.THREE,
                Rank.TEN, Rank.KING));
        String beforeTurn = log.substring(0, log.indexOf("Ход дилера"));
        assertTrue(beforeTurn.contains("Карты дилера: [Туз червей (11), <закрытая карта>]"));
        assertFalse(beforeTurn.contains("Тройка треф"));
        assertTrue(log.contains("Дилер открывает закрытую карту Тройка треф"));
        assertTrue(log.contains("Туз червей (1)"));
        assertTrue(log.contains(" > 24"));
        assertTrue(log.contains("Вы выиграли раунд!"));
    }

    @Test
    void dealerDrawsAtSixteenAndStopsAtSeventeen() {
        Deck cards = deck(Rank.NINE, Rank.TEN, Rank.EIGHT, Rank.SIX, Rank.ACE, Rank.FIVE);
        String log = play("0\n0\n", cards);
        assertEquals(1, cards.getRemainingCardsCount());
        assertTrue(log.contains("Ничья!"));
    }

    @Test
    void dealerStandsOnSoftSeventeen() {
        String log = play("0\n0\n", deck(Rank.TEN, Rank.ACE, Rank.SIX, Rank.SIX));
        assertTrue(log.contains("Дилер выиграл раунд."));
    }

    @Test
    void twentyOneAfterHitPassesTurnToDealer() {
        String log = play("1\n0\n", deck(Rank.TEN, Rank.KING, Rank.FIVE, Rank.NINE, Rank.SIX));
        assertEquals(1L, log.lines().filter("Ваш ход"::equals).count());
        assertTrue(log.contains("Ход дилера"));
        assertTrue(log.contains("Вы выиграли раунд!"));
    }

    @Test
    void mainEndsCleanlyWhenInputIsClosed() {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream console = new PrintStream(output, true, UTF_8)) {
            System.setIn(InputStream.nullInputStream());
            System.setOut(console);
            BlackjackGame.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        String log = output.toString(UTF_8);
        assertTrue(log.contains("Добро пожаловать в Блэкджек!"));
        assertTrue(log.contains("Раунд 1"));
        assertFalse(log.contains("Раунд 2"));
        assertTrue(log.contains("Спасибо за игру!"));
    }
}
