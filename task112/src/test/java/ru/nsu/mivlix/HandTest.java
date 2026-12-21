package ru.nsu.mivlix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HandTest {
    @Test
    void aceChangesValueWhenAnotherCardWouldCauseBust() {
        Hand hand = new Hand();
        hand.addCard(new Card(Rank.ACE, Suit.CLUBS));
        hand.addCard(new Card(Rank.THREE, Suit.CLUBS));
        assertEquals(14, hand.getScore());
        assertEquals("Туз треф (11)", hand.formatCardAt(0));
        hand.addCard(new Card(Rank.TEN, Suit.SPADES));
        assertEquals(14, hand.getScore());
        assertEquals("Туз треф (1)", hand.formatCardAt(0));
        hand.addCard(new Card(Rank.KING, Suit.DIAMONDS));
        assertTrue(hand.isBust());
    }

    @Test
    void onlyOneAceCanCountAsEleven() {
        Hand hand = new Hand();
        hand.addCard(new Card(Rank.ACE, Suit.CLUBS));
        hand.addCard(new Card(Rank.ACE, Suit.HEARTS));
        hand.addCard(new Card(Rank.NINE, Suit.SPADES));
        assertEquals(21, hand.getScore());
        assertFalse(hand.isBlackjack());
        hand.addCard(new Card(Rank.TWO, Suit.CLUBS));
        assertEquals(13, hand.getScore());
    }

    @Test
    void aceAndFaceCardGiveBlackjack() {
        Hand hand = new Hand();
        hand.addCard(new Card(Rank.ACE, Suit.SPADES));
        hand.addCard(new Card(Rank.QUEEN, Suit.HEARTS));
        assertTrue(hand.isBlackjack());
        assertFalse(hand.isBust());
    }
}
