package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.jx.blackjackl.shared.card;

public class AggressiveCardCountingBettingStrategyTest{
    AggressiveCardCountingBettingStrategy cardCountingBettingStrategy;
    private DumbCardCounter cardCounter;

    @BeforeEach
    void beforeEach(){
        cardCounter = new DumbCardCounter();
        cardCountingBettingStrategy = new AggressiveCardCountingBettingStrategy(1, cardCounter);
    }

    @Test
    void shouldBetBaseAmountIfCountIsLessThanOne(){
        assertEquals(1, cardCountingBettingStrategy.getBetAmount());
        cardCounter.updateCount(card(Rank.TEN));
        assertEquals(1, cardCountingBettingStrategy.getBetAmount());
    }

    @Test
    void shouldMultiplyBaseAmountByCountMinusOneIfCountIsGreaterThanOne(){
        cardCounter.updateCount(card(Rank.TWO));
        assertEquals(1, cardCountingBettingStrategy.getBetAmount());
        cardCounter.updateCount(card(Rank.TWO));
        assertEquals(10, cardCountingBettingStrategy.getBetAmount());
        cardCounter.updateCount(card(Rank.TWO));
        assertEquals(10, cardCountingBettingStrategy.getBetAmount());
    }
}
