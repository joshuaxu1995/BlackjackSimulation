package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jx.blackjackl.Rank.JACK;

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
