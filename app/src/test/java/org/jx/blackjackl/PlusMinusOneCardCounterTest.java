package org.jx.blackjackl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jx.blackjackl.Rank.*;
import static org.jx.blackjackl.shared.card;

public class PlusMinusOneCardCounterTest {

    private PlusMinusOneCardCounter cardCounter;

    @BeforeEach
    void beforeEach(){
        cardCounter = new PlusMinusOneCardCounter(1);
    }

    @Test
    void canUpdateCount(){
        updateCountAndAssert(card(TWO), 1);
        updateCountAndAssert(card(THREE), 2);
        updateCountAndAssert(card(FOUR), 3);
        updateCountAndAssert(card(FIVE), 4);
        updateCountAndAssert(card(SIX), 5);

        updateCountAndAssert(card(SEVEN), 5);
        updateCountAndAssert(card(EIGHT), 5);
        updateCountAndAssert(card(NINE), 5);

        updateCountAndAssert(card(TEN), 4);
        updateCountAndAssert(card(JACK), 3);
        updateCountAndAssert(card(QUEEN), 2);
        updateCountAndAssert(card(KING), 1);
        updateCountAndAssert(card(ACE), 0);
    }

    @Test
    void resetCountShouldUpdateCountToZero(){
        updateCountAndAssert(card(TWO), 1);
        cardCounter.resetCount();
        assertEquals(0, cardCounter.getTrueCount());
        updateCountAndAssert(card(TWO), 1);
        assertEquals(1, cardCounter.getTrueCount());
    }

    @Test
    void shouldDivideCountByNumberOfDecks(){
        cardCounter = new PlusMinusOneCardCounter(6);
        for (int i = 0; i < 52; i++){
            cardCounter.updateCount(card(TWO));
            cardCounter.updateCount(card(TEN));
        }
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));
        cardCounter.updateCount(card(THREE));

        assertEquals(2, cardCounter.getTrueCount());
    }

    @Test
    void shouldRoundDownForCount(){
        cardCounter = new PlusMinusOneCardCounter(2);
        updateCountAndAssert(card(TWO), 0);
        updateCountAndAssert(card(THREE), 1);

        cardCounter = new PlusMinusOneCardCounter(2);
        updateCountAndAssert(card(JACK), -1);
        updateCountAndAssert(card(TEN), -1);
    }

    private void updateCountAndAssert(Card card, int expectedCount){
        cardCounter.updateCount(card);
        assertEquals(expectedCount, cardCounter.getTrueCount());
    }

}
