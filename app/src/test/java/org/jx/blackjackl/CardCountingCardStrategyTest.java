package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.jx.blackjackl.shared.*;

import org.junit.jupiter.api.Test;

public class CardCountingCardStrategyTest {

    @Test
    void canTakeInsuranceIfTrueCountIsAtLeast3(){
        var cardCounter = new SettableCardCounter();
        CardCountingCardStrategy strategy = new CardCountingCardStrategy(false, cardCounter);
        assertFalse(strategy.shouldTakeInsurance());
        cardCounter.count = 3;
        assertTrue(strategy.shouldTakeInsurance());
    }

    @Test
    void canHandleSplitsForTensAgainstFours(){
        assertSplitActionByCount(Rank.TEN, 4, 6, Action.SPLIT, 5, Action.STAND);
    }

    @Test
    void canHandleSplitsForTensAgainstFives(){
        assertSplitActionByCount(Rank.TEN, 5, 5, Action.SPLIT, 4, Action.STAND);
    }

    @Test
    void canHandleSplitsForTensAgainstSixes(){
        assertSplitActionByCount(Rank.TEN, 6, 4, Action.SPLIT, 3, Action.STAND);
    }

    @Test
    void canHandleTwoCard16AgainstDealer10(){
        assertHardActionByCount(16, 10, 2, 0, Action.HIT, -1, Action.STAND);
    }

    @Test
    void canHandleThreeCard16AgainstDealer10(){
        assertHardActionByCount(16, 10, 3, 0, Action.HIT, -1, Action.STAND);
    }

    private void assertHardActionByCount(int handTotal, int dealerCard, int cardCount,
                                          int count1, Action expectedAction1, int count2, Action expectedAction2) {
        var cardCounter = new SettableCardCounter();
        CardCountingCardStrategy strategy = new CardCountingCardStrategy(false, cardCounter);
        cardCounter.count = count1;
        var action = strategy.getAction(shared.handByValue(handTotal, cardCount), dealerCard);
        assertEquals(expectedAction1, action);
        cardCounter.count = count2;
        action = strategy.getAction(shared.handByValue(handTotal, cardCount), dealerCard);
        assertEquals(expectedAction2, action);
    }

    private void assertSplitActionByCount(Rank rank, int dealerCard,
                                          int count1, Action expectedAction1,
                                          int count2, Action expectedAction2) {
        var cardCounter = new SettableCardCounter();
        CardCountingCardStrategy strategy = new CardCountingCardStrategy(false, cardCounter);

        cardCounter.count = count1;
        var action = strategy.getAction(shared.splitHand(rank), dealerCard);
        assertEquals(expectedAction1, action);

        cardCounter.count = count2;
        action = strategy.getAction(shared.splitHand(rank), dealerCard);
        assertEquals(expectedAction2, action);
    }
}
