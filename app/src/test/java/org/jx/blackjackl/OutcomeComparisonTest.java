package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import static org.jx.blackjackl.shared.blackJackhand;
import static org.jx.blackjackl.shared.card;

public class OutcomeComparisonTest {
    @Test
    void blackJacksWinOrPush(){
        var playerHand = blackJackhand();
        var dealerHand = blackJackhand();
        assertEquals(BlackjackComparisonStatus.BOTH_BLACKJACK, OutcomeComparison.bjComparison(dealerHand, playerHand));

        var nonBlackJackhand = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE)));
        dealerHand = nonBlackJackhand;
        assertEquals(BlackjackComparisonStatus.PLAYER_BLACKJACK, OutcomeComparison.bjComparison(dealerHand, playerHand));

        dealerHand = blackJackhand();
        playerHand = nonBlackJackhand;
        assertEquals(BlackjackComparisonStatus.DEALER_BLACKJACK, OutcomeComparison.bjComparison(dealerHand, playerHand));

        dealerHand = nonBlackJackhand;
        playerHand = nonBlackJackhand;
        assertEquals(BlackjackComparisonStatus.NO_BLACKJACK, OutcomeComparison.bjComparison(dealerHand, playerHand));
    }

    @Test
    void bustedDealerHandIsPlayerWin(){
        var dealerHand = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE), card(Rank.TEN)));
        var playerHand = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE)));
        assertEquals(Outcome.PLAYER_WIN_DEALER_BUST, OutcomeComparison.noBjCompare(dealerHand, playerHand));
    }


    @Test
    void NonBlackJackHigherValueWins(){
        var thirteen = new Hand(5, List.of(card(Rank.TEN), card(Rank.THREE)));
        var playerHand = thirteen;
        var dealerHand = thirteen;
        assertEquals(Outcome.PUSH, OutcomeComparison.noBjCompare(dealerHand, playerHand));

        var twelve = new Hand(5, List.of(card(Rank.TEN), card(Rank.TWO)));
        dealerHand = twelve;
        assertEquals(Outcome.PLAYER_WIN_FACEOFF, OutcomeComparison.noBjCompare(dealerHand, playerHand));

        var fourteen = new Hand(5, List.of(card(Rank.TEN), card(Rank.FOUR)));
        dealerHand = fourteen;
        assertEquals(Outcome.DEALER_WIN_FACEOFF, OutcomeComparison.noBjCompare(dealerHand, playerHand));
    }
}
