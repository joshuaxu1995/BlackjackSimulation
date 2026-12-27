package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jx.blackjackl.Rank.JACK;
import static org.jx.blackjackl.Rank.QUEEN;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Nested;

public class SessionTest {

    private List<Player> players;

    @BeforeEach
    void beforeEach(){
        players = List.of(new Player("player1", 500, new BasicCardStrategy(true), new FlatBettingStrategy(5)));
    }

    @Test
    void playerWinHand(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.THREE), shared.card(Rank.NINE), shared.card(Rank.FOUR), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(505, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.PLAYER_WIN));
    }

    private Session getSession(List<Player> players, TestDeckRevealer testDeckRevealer) {
        return new Session(players, ConfigurationRules.defaultRules(), testDeckRevealer);
    }

    @Test
    void playerLoseHandToRank(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.THREE), shared.card(Rank.SIX), shared.card(Rank.FOUR), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void playerBusted(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.FOUR), shared.card(Rank.TEN), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void playerSurrender(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.SIX), shared.card(Rank.TEN), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(497.5, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void playerCrazySplitDoubleLoss(){
        var deck = List.of(
            shared.card(Rank.EIGHT), shared.card(Rank.THREE), shared.card(Rank.EIGHT), shared.card(Rank.SIX), shared.card(Rank.EIGHT),
            shared.card(QUEEN), shared.card(Rank.THREE), shared.card(Rank.TWO), shared.card(Rank.FOUR), shared.card(Rank.FOUR), shared.card(Rank.ACE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(475, players.getFirst().getPayroll());
        assertEquals(3, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void playerDoubleWin(){
        var deck = List.of(
            shared.card(Rank.FOUR), shared.card(Rank.THREE), shared.card(Rank.SIX), shared.card(Rank.FOUR), shared.card(JACK),
            shared.card(QUEEN));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(510, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.PLAYER_WIN));
    }

    @Test
    void playerBlackjack(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.SIX), shared.card(Rank.ACE), shared.card(Rank.SIX));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(507.5, players.getFirst().getPayroll());
    }

    @Test
    void blackjackPush(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.ACE), shared.card(Rank.ACE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(500, players.getFirst().getPayroll());
    }

    @Test
    void dealerShowingTenBlackjackNoFurtherAction(){
        var deck = List.of(
            shared.card(Rank.TWO), shared.card(Rank.TEN), shared.card(Rank.TWO), shared.card(Rank.ACE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
    }

    @Test
    void insuranceWinShouldPayOutHalfBet(){
        players = List.of(new Player("player1", 500, new DumbCardStrategy(), new FlatBettingStrategy(5)));
        var deck = List.of(
            shared.card(Rank.TWO), shared.card(Rank.ACE), shared.card(Rank.TWO), shared.card(Rank.TEN));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(500, players.getFirst().getPayroll());
    }

    @Test
    void insuranceBetLostAlongWithOriginalBet(){
        players = List.of(new Player("player1", 500, new DumbCardStrategy(), new FlatBettingStrategy(5)));
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.ACE), shared.card(Rank.NINE), shared.card(Rank.NINE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(492.5, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void noInsurancePlayerLosesToBlackjack(){
        players = List.of(new Player("player1", 500, new BasicCardStrategy(true), new FlatBettingStrategy(5)));
        var deck = List.of(
            shared.card(Rank.TWO), shared.card(Rank.ACE), shared.card(Rank.TWO), shared.card(Rank.TEN));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, session.outcomes.get(Outcome.DEALER_WIN));
    }

    @Test
    void aceCountsAsOneWhenALaterCardWouldBust(){
        var hand = Hand.firstCardToHand(5, shared.card(Rank.ACE));
        hand.addSecondHardToHand(shared.card(Rank.FIVE));
        hand.takeAction(Action.HIT, new TestDeckRevealer(List.of(shared.card(Rank.TEN))));
        assertEquals(16, hand.value().sum());
    }
}
