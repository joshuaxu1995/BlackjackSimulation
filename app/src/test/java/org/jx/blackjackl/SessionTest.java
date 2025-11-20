package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.jx.blackjackl.Rank.JACK;
import static org.jx.blackjackl.Rank.QUEEN;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Nested;

public class SessionTest {

    private List<Player> players;

    @BeforeEach
    void beforeEach(){
        players = new ArrayList<>();
        players.add(new Player("player1", 500, new BasicCardStrategy(true), new FlatBettingStrategy(5)));
    }

    @Test
    void cannotHaveTwoPlayersWithSameName(){
        List<Card> deck = List.of();
        players.add(new Player("player1", 500, new BasicCardStrategy(true), new FlatBettingStrategy(5)));
        var exception = assertThrows(IllegalArgumentException.class, () -> getSession(players, new TestDeckRevealer(deck)));
        assertEquals("Players cannot have two players with same name: player1", exception.getMessage());
    }

    @Test
    void playerWinHand(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.THREE), shared.card(Rank.NINE), shared.card(Rank.FOUR), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(505, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.PLAYER_WIN_FACEOFF));
    }


    @Test
    void canPlayMultipleROunds(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.NINE), 
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.NINE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRounds(2);
        assertEquals(2, getOutcomeForPlayer(session, "player1", Outcome.PLAYER_WIN_FACEOFF));
    }

    private long getOutcomeForPlayer(Session session, String player, Outcome outcome){
        return session.outcomes.get(player).get(outcome);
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
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.DEALER_WIN_FACEOFF));
    }

    @Test
    void canPlayMultiplePlayersAndGetOutcomes(){
        players.add(new Player("player2", 500, new BasicCardStrategy(true), new FlatBettingStrategy(5)));
        
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN), 
            shared.card(Rank.TEN), shared.card(Rank.NINE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(List.of("player1", "player2"), new ArrayList<>(session.outcomes.keySet()));
    }

    @Test
    void playerBusted(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.FOUR), shared.card(Rank.TEN), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.DEALER_WIN_PLAYER_BUST));
    }

    @Test
    void dealerBustedWIn(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.FOUR), shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(505, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.PLAYER_WIN_DEALER_BUST));
    }

    @Test
    void playerSurrender(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.SIX), shared.card(Rank.TEN), shared.card(JACK));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(497.5, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.DEALER_PARTIAL_WIN_SURRENDER));
    }

    @Test
    void playerCrazySplitDoubleLoss(){
        var deck = List.of(
            shared.card(Rank.EIGHT), shared.card(Rank.THREE), shared.card(Rank.EIGHT), shared.card(Rank.SIX), shared.card(Rank.EIGHT),
            shared.card(QUEEN), shared.card(Rank.THREE), shared.card(Rank.TWO), shared.card(Rank.FOUR), shared.card(Rank.FOUR), shared.card(Rank.ACE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(475, players.getFirst().getPayroll());
        assertEquals(3, getOutcomeForPlayer(session, "player1", Outcome.DEALER_WIN_FACEOFF));
    }

    @Test
    void playerDoubleWin(){
        var deck = List.of(
            shared.card(Rank.FOUR), shared.card(Rank.THREE), shared.card(Rank.SIX), shared.card(Rank.FOUR), shared.card(JACK),
            shared.card(QUEEN));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(510, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.PLAYER_WIN_FACEOFF));
    }

    @Test
    void playerBlackjack(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.SIX), shared.card(Rank.ACE), shared.card(Rank.SIX));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(507, players.getFirst().getPayroll());
    }

    @Test
    void blackjackPush(){
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN), shared.card(Rank.TEN));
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
        assertEquals(497.5, players.getFirst().getPayroll());
    }

    @Test
    void insuranceBetLostAlongWithOriginalBet(){
        players = List.of(new Player("player1", 500, new DumbCardStrategy(), new FlatBettingStrategy(5)));
        var deck = List.of(
            shared.card(Rank.TEN), shared.card(Rank.ACE), shared.card(Rank.NINE), shared.card(Rank.NINE));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(492.5, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.DEALER_WIN_FACEOFF));
    }

    @Test
    void noInsurancePlayerLosesToBlackjack(){
        players = List.of(new Player("player1", 500, new BasicCardStrategy(true), new FlatBettingStrategy(5)));
        var deck = List.of(
            shared.card(Rank.TWO), shared.card(Rank.ACE), shared.card(Rank.TWO), shared.card(Rank.TEN));
        var session = getSession(players, new TestDeckRevealer(deck));
        session.playRound();
        assertEquals(495, players.getFirst().getPayroll());
        assertEquals(1, getOutcomeForPlayer(session, "player1", Outcome.DEALER_WIN_BLACKJACK));
    }
}
