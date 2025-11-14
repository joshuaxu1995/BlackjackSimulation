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
    void canHandle16AgainstDealer10(){
        assertHardActionByCount(16, 10, 0, Action.STAND, -1, Action.HIT);
    }

    @Test
    void canHandle16AgainstDealer9(){
        assertHardActionByCount(16, 9, 5, Action.STAND, 4, Action.HIT);
    }

    @Test
    void canHandle15AgainstDealer10(){
        assertHardActionByCount(15, 10, 4, Action.STAND, 3, Action.HIT);
    }

    @Test
    void canHandle12AgainstDealer3(){
        assertHardActionByCount(12, 3, 2, Action.STAND, 1, Action.HIT);
    } 

    @Test
    void canHandle12AgainstDealer2(){
        assertHardActionByCount(12, 2, 3, Action.STAND, 2, Action.HIT);
    } 

    @Test
    void canHandle12AgainstDealer4(){
        assertHardActionByCount(12, 4, 0, Action.STAND, -1, Action.HIT);
    } 


    @Test
    void canHandle12AgainstDealer5(){
        assertHardActionByCount(12, 5, -2, Action.STAND, -3, Action.HIT);
    } 

    @Test
    void canHandle12AgainstDealer6(){
        assertHardActionByCount(12, 6, -1, Action.STAND, -2, Action.HIT);
    } 

    @Test
    void canHandle13AgainstDealer2(){
        assertHardActionByCount(13, 2, -1, Action.STAND, -2, Action.HIT);
    } 

    @Test
    void canHandle13AgainstDealer3(){
        assertHardActionByCount(13, 3, -2, Action.STAND, -3, Action.HIT);
    } 

    @Test
    void canHandleInitial9AgainstDealer2(){
        assertHardActionByCount(9, 2, 1, Action.DOUBLE, 0, Action.HIT);
    }

    @Test
    void canHandleInitial9AgainstDealer7(){
        assertHardActionByCount(9, 7, 3, Action.DOUBLE, 2, Action.HIT);
    }

    @Test
    void canHandleInitial10AgainstDealer10(){
        assertHardActionByCount(10, 10, 4, Action.DOUBLE, 3, Action.HIT);
    }

    @Test
    void canHandleInitial10AgainstDealer11(){
        assertHardActionByCount(10, 11, 4, Action.DOUBLE, 3, Action.HIT);
    }

    @Test
    void canHandleInitial11AgainstDealer11(){
        assertHardActionByCount(11, 11, 1, Action.DOUBLE, 0, Action.HIT);
    }

    private void assertHardActionByCount(int handTotal, int dealerCard,
                                          int count1, Action expectedAction1, int count2, Action expectedAction2) {
        var cardCounter = new SettableCardCounter();
        CardCountingCardStrategy strategy = new CardCountingCardStrategy(false, cardCounter);
        cardCounter.count = count1;
        var action = strategy.getAction(shared.handByValue(handTotal), dealerCard);
        assertEquals(expectedAction1, action);
        cardCounter.count = count2;
        action = strategy.getAction(shared.handByValue(handTotal), dealerCard);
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
