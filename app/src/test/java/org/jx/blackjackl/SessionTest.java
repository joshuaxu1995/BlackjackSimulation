package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import static org.jx.blackjackl.shared.card;

import java.util.List;

public class SessionTest {
    
    static Hand blackJackhand(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.ACE);
        var hand = new Hand(5, List.of(card1, card2));
        return hand;
    }

    @Test
    void playerWinHand(){
        
        // var session = new Session(List.of(new Player("player1", 500, new DumbPlayerStrategy())), 
        // () ->  )   
    }

    @Test
    void blackJacksWinOrPush(){
        var playerHand = blackJackhand();
        var dealerHand = blackJackhand();
        assertEquals(Session.Outcome.PUSH, Session.compare(dealerHand, playerHand));

        var nonBlackJackhand = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE)));
        dealerHand = nonBlackJackhand;
        assertEquals(Session.Outcome.PLAYER_BLACKJACK, Session.compare(dealerHand, playerHand));

        dealerHand = blackJackhand();
        playerHand = nonBlackJackhand;
        assertEquals(Session.Outcome.DEALER_WIN, Session.compare(dealerHand, playerHand));
    }

    @Test
    void bustedDealerHandIsPlayerWin(){
        var dealerHand = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE), card(Rank.TEN)));
        var playerHand = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE)));
        assertEquals(Session.Outcome.PLAYER_WIN, Session.compare(dealerHand, playerHand));
    }


    @Test
    void NonBlackJackHigherValueWins(){
        var thirteen = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE)));
        var playerHand = thirteen;
        var dealerHand = thirteen;
        assertEquals(Session.Outcome.PUSH, Session.compare(dealerHand, playerHand));

        var twelve = new Hand(5, List.of(card(Rank.TEN), card(Rank.TWO)));
        dealerHand = twelve;
        assertEquals(Session.Outcome.PLAYER_WIN, Session.compare(dealerHand, playerHand));

        var fourteen = new Hand(5, List.of(card(Rank.TEN), card(Rank.FOUR)));
        dealerHand = fourteen;
        assertEquals(Session.Outcome.DEALER_WIN, Session.compare(dealerHand, playerHand));
    }

}
