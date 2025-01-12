package org.jx.blackjackl;

import org.junit.jupiter.api.Test;

public class CardCountingCardStrategyTest {
    
    @Test
    void canTakeInsuranceIfTrueCountIsAtLeast3(){
        var cardCounter = new DumbCardCounter();
        CardCountingCardStrategy strategy = new CardCountingCardStrategy(false, cardCounter);
    }
}
