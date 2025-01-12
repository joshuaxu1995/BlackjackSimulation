package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}
