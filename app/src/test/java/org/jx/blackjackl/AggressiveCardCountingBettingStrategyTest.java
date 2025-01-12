package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.jx.blackjackl.shared.card;

public class AggressiveCardCountingBettingStrategyTest{
    AggressiveCardCountingBettingStrategy cardCountingBettingStrategy;
    private SettableCardCounter cardCounter;

    @BeforeEach
    void beforeEach(){
        cardCounter = new SettableCardCounter();
        cardCountingBettingStrategy = new AggressiveCardCountingBettingStrategy(1, cardCounter);
    }

    @Test
    void shouldBetBaseAmountIfCountIsLessThanOne(){
        assertEquals(1, cardCountingBettingStrategy.getBetAmount());
        cardCounter.count = -1;
        assertEquals(1, cardCountingBettingStrategy.getBetAmount());
    }

    @Test
    void shouldMultiplyBaseAmountByCountMinusOneIfCountIsGreaterThanOne(){
        cardCounter.count = 1;
        assertEquals(1, cardCountingBettingStrategy.getBetAmount());
        cardCounter.count = 2;
        assertEquals(10, cardCountingBettingStrategy.getBetAmount());
        cardCounter.count = 3;
        assertEquals(10, cardCountingBettingStrategy.getBetAmount());
    }
}
