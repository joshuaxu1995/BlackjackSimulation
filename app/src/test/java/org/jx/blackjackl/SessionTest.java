package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jx.blackjackl.Rank.JACK;
import static org.jx.blackjackl.Rank.QUEEN;

import java.util.List;

import org.junit.jupiter.api.Test;

public class SessionTest {
    
    @Test
    void playerWinHand(){
        var players = List.of(new Player("player1", 500, new BasicPlayerStrategy()));
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.THREE), shared.card(Rank.NINE), shared.card(Rank.FOUR), shared.card(JACK));
        var testDeckRevealer = new TestDeckRevealer(deck);
        var session = new Session(players, testDeckRevealer);
        session.playRound();
        assertEquals(505, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.PLAYER_WIN));
    }

    @Test
    void playerLoseHandToRank(){
        var players = List.of(new Player("player1", 500, new BasicPlayerStrategy()));
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.THREE), shared.card(Rank.SIX), shared.card(Rank.FOUR), shared.card(JACK));
        var testDeckRevealer = new TestDeckRevealer(deck);
        var session = new Session(players, testDeckRevealer);
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void playerBusted(){
        var players = List.of(new Player("player1", 500, new BasicPlayerStrategy()));
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.SIX), shared.card(Rank.TEN), shared.card(JACK));
        var testDeckRevealer = new TestDeckRevealer(deck);
        var session = new Session(players, testDeckRevealer);
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }


    @Test
    void playerCrazySplitDoubleLoss(){
        var players = List.of(new Player("player1", 500, new BasicPlayerStrategy()));
        var deck = List.of(
            shared.card(Rank.EIGHT), shared.card(Rank.THREE), shared.card(Rank.EIGHT), shared.card(Rank.SIX), shared.card(Rank.EIGHT),
            shared.card(QUEEN), shared.card(Rank.THREE), shared.card(Rank.TWO), shared.card(Rank.FOUR), shared.card(Rank.FOUR), shared.card(Rank.ACE)); 
        var testDeckRevealer = new TestDeckRevealer(deck);
        var session = new Session(players, testDeckRevealer);
        session.playRound();
        assertEquals(475, players.getFirst().getPayroll());
        assertEquals(3, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void playerDoubleWin(){
        var players = List.of(new Player("player1", 500, new BasicPlayerStrategy()));
        var deck = List.of(
            shared.card(Rank.FOUR), shared.card(Rank.THREE), shared.card(Rank.SIX), shared.card(Rank.FOUR), shared.card(JACK),
            shared.card(QUEEN));
        var testDeckRevealer = new TestDeckRevealer(deck);
        var session = new Session(players, testDeckRevealer);
        session.playRound();
        assertEquals(510, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.PLAYER_WIN));
    }

    @Test
    void playerBlackjack(){
        var players = List.of(new Player("player1", 500, new BasicPlayerStrategy()));
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.SIX), shared.card(Rank.ACE), shared.card(Rank.SIX));
        var testDeckRevealer = new TestDeckRevealer(deck);
        var session = new Session(players, testDeckRevealer);
        session.playRound();
        assertEquals(507, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.PLAYER_BLACKJACK));
    }
}
