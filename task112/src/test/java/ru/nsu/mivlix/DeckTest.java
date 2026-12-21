package ru.nsu.mivlix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DeckTest {
    @Test
    void singleDeckContainsEveryCardOnce() {
        Deck deck = new Deck(1);
        assertEquals(52, deck.getRemainingCardsCount());
        Set<Card> cards = new HashSet<>();
        for (int i = 0; i < 52; i++) {
            assertTrue(cards.add(deck.drawCard()));
        }
        assertEquals(0, deck.getRemainingCardsCount());
        assertThrows(IllegalStateException.class, deck::drawCard);
    }

    @Test
    void fourDecksContainTwoHundredAndEightCards() {
        assertEquals(208, new Deck(4).getRemainingCardsCount());
    }

    @Test
    void deckCountMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new Deck(0));
        assertThrows(IllegalArgumentException.class, () -> new Deck(-1));
    }
}
