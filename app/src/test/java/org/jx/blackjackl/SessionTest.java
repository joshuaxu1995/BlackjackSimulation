package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.jx.blackjackl.shared.card;

public class SessionTest {
    
    static Hand blackJackhand(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.ACE);
        var hand = Hand.startingHand(5, card1, card2);
        return hand;
    }

    @Test
    void blackJacksWinOrPush(){
        var playerHand = blackJackhand();
        var dealerHand = blackJackhand();
        assertEquals(Session.Outcome.PUSH, Session.compare(dealerHand, playerHand));

        var nonBlackJackhand = Hand.startingHand(5, card(Rank.TEN), card(Rank.THREE));
        dealerHand = nonBlackJackhand;
        assertEquals(Session.Outcome.PLAYER_WIN, Session.compare(dealerHand, playerHand));

        dealerHand = blackJackhand();
        playerHand = nonBlackJackhand;
        assertEquals(Session.Outcome.DEALER_WIN, Session.compare(dealerHand, playerHand));
    }


    @Test
    void NonBlackJackHigherValueWins(){
        var thirteen = Hand.startingHand(5, card(Rank.TEN), card(Rank.THREE));
        var playerHand = thirteen;
        var dealerHand = thirteen;
        assertEquals(Session.Outcome.PUSH, Session.compare(dealerHand, playerHand));

        var twelve = Hand.startingHand(5, card(Rank.TEN), card(Rank.TWO));
        dealerHand = twelve;
        assertEquals(Session.Outcome.PLAYER_WIN, Session.compare(dealerHand, playerHand));

        var fourteen = Hand.startingHand(5, card(Rank.TEN), card(Rank.FOUR));
        dealerHand = fourteen;
        assertEquals(Session.Outcome.DEALER_WIN, Session.compare(dealerHand, playerHand));
    }

}
