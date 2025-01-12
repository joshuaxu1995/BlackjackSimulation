package org.jx.blackjackl;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jx.blackjackl.shared.card;

public class DealerTest {
    
    @Test
    void dealerShouldHitBelowSeventeenOrStand(){
        var deckRevealer = new TestDeckRevealer(List.of(
            shared.card(Rank.TWO),
            shared.card(Rank.FOUR)));
        var dealer = new Dealer(true);
        dealer.replaceHand(new Hand(0, List.of(card(Rank.FIVE), card(Rank.TEN))));
        dealer.playHand(deckRevealer, -1);
        var hand = dealer.initialHand();
        assertEquals(17, hand.value().sum());
    }

    @Test
    void dealerShouldHitOnSoftSeventeenIfConfigured(){
        var deckRevealer = new TestDeckRevealer(List.of(
            shared.card(Rank.TWO),
            shared.card(Rank.THREE)));
        var dealer = new Dealer(true);
        dealer.replaceHand(new Hand(0, List.of(card(Rank.FOUR), card(Rank.ACE))));
        dealer.playHand(deckRevealer, -1);
        var hand = dealer.initialHand();
        assertEquals(20, hand.value().sum());
    }


    @Test
    void dealerShouldStandOnSoftSeventeenIfConfigured(){
        var deckRevealer = new TestDeckRevealer(List.of(
            shared.card(Rank.TWO),
            shared.card(Rank.THREE)));
        var dealer = new Dealer(false);
        dealer.replaceHand(new Hand(0, List.of(card(Rank.FOUR), card(Rank.ACE))));
        dealer.playHand(deckRevealer, -1);
        var hand = dealer.initialHand();
        assertEquals(17, hand.value().sum());
    }
}
