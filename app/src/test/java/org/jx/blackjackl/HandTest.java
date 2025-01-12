package org.jx.blackjackl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.jx.blackjackl.Hand.Type;
import static org.jx.blackjackl.shared.card;

public class HandTest {

    @Test
    void canReturnHandSum(){
        var card1= card(Rank.NINE);
        var card2 = card(Rank.FOUR);
        var card3 = card(Rank.FIVE);
        var hand = new Hand(5, List.of(card1, card2, card3));
        var value = hand.value();
        assertEquals(Type.HARD, value.type());
        assertEquals(18, value.sum());
    }

    @Test
    void canIndicateSoftHand(){
        var card1= card(Rank.ACE);
        var card2 = card(Rank.ACE);
        var hand = new Hand(5, List.of(card1, card2));
        var value = hand.value();
        assertEquals(Type.SOFT, value.type());
        assertEquals(12, value.sum());
    }

    @Test
    void canIndicateSplittableHand(){
        var card1= card(Rank.EIGHT);
        var card2 = card(Rank.EIGHT);
        var hand = new Hand(5, List.of(card1, card2));
        assertTrue(hand.canAction(Action.SPLIT));
    }
    
    @Test
    void differentValuesCannotBeSplit(){
        var card1= card(Rank.THREE);
        var card2 = card(Rank.JACK);
        var hand = new Hand(5, List.of(card1, card2));
        assertFalse(hand.canAction(Action.SPLIT));
    }

    @Test
    void cannotSplitMoreThanTwoCards(){
        var card1= card(Rank.THREE);
        var card2 = card(Rank.THREE);
        var card3 = card(Rank.FOUR);
        var hand = new Hand(5, List.of(card1, card2, card3));
        assertFalse(hand.canAction(Action.SPLIT));
    }

    @Test
    void canDoubleTwoCards(){
        var card1= card(Rank.THREE);
        var card2 = card(Rank.NINE);
        var hand = new Hand(5, List.of(card1, card2));
        assertTrue(hand.canAction(Action.DOUBLE));
    }

    @Test
    void cannotDoubleMoreThanTwoCards(){
        var card1= card(Rank.THREE);
        var card2 = card(Rank.FOUR);
        var card3 = card(Rank.FIVE);
        var hand = new Hand(5, List.of(card1, card2, card3));
        assertFalse(hand.canAction(Action.DOUBLE));
    }

    @Test
    void canSurrenderTwoCards(){
        var card1= card(Rank.THREE);
        var card2 = card(Rank.NINE);
        var hand = new Hand(5, List.of(card1, card2));
        assertTrue(hand.canAction(Action.SURRENDER));
    }

    @Test
    void cannotSurrenderMoreThanTwoCards(){
        var card1= card(Rank.THREE);
        var card2 = card(Rank.FOUR);
        var card3 = card(Rank.FIVE);
        var hand = new Hand(5, List.of(card1, card2, card3));
        assertFalse(hand.canAction(Action.SURRENDER));
    }


    @Test
    void greaterThan21SumIsBusted(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.SIX);
        var card3 = card(Rank.QUEEN);
        var hand = new Hand(5, List.of(card1, card2, card3));
        assertTrue(hand.busted());
    }

    @Test
    void LessThanEqual21SumIsBusted(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.THREE);
        var card3 = card(Rank.EIGHT);
        var hand = new Hand(5, List.of(card1, card2, card3));
        assertFalse(hand.busted());
    }


    @Test
    void twoCardSumming21IsBlackJack(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.ACE);
        var hand = new Hand(5, List.of(card1, card2));
        assertTrue(hand.isBlackJack());
    }

    @Test
    void threeCardsSumming21IsNotBlackJack(){
        var card1= card(Rank.TEN);
        var card2 = card(Rank.TEN);
        var card3 = card(Rank.ACE);
        var hand = new Hand(5, List.of(card1, card2, card3));
        assertFalse(hand.isBlackJack());
    }

    @org.junit.jupiter.api.Nested
    class Hit{

        private Hand hand;

        @BeforeEach
        void beforeEach(){
            var card1= card(Rank.TEN);
            var card2 = card(Rank.FOUR);
            hand = new Hand(5, List.of(card1, card2));
        }

        @Test
        void resultsInNewHand(){
            hand.takeAction(Action.HIT, new TestDeckRevealer(List.of(card(Rank.EIGHT))));
            assertEquals(22, hand.value().sum());
        }

        @Test
        void maintainSameBet(){
            assertEquals(5, hand.betSize());
        }

        @Test
        void turnEndedIfBusted(){
            hand.takeAction(Action.HIT, new TestDeckRevealer(List.of(card(Rank.EIGHT))));
            assertTrue(hand.turnEnded());
        }

        @Test
        void turnNotEndedIfNoBust(){
            hand.takeAction(Action.HIT, new TestDeckRevealer(List.of(card(Rank.SIX))));
            assertFalse(hand.turnEnded());
        }
    }


    @org.junit.jupiter.api.Nested
    class DoubleDown
    {
        private Hand hand;

        @BeforeEach
        void beforeEach(){
            var card1= card(Rank.TEN);
            var card2 = card(Rank.FOUR);
            hand = new Hand(5, List.of(card1, card2));
            hand.takeAction(Action.DOUBLE, new TestDeckRevealer(List.of(card(Rank.FOUR))));
        }

        @Test
        void resultsInNewHand(){
            assertEquals(18, hand.value().sum());
        }

        @Test
        void doubleOriginalBet(){
            assertEquals(10, hand.betSize());
        }

        @Test
        void turnEnded(){
           assertTrue(hand.turnEnded());
        }
    }

    @org.junit.jupiter.api.Nested
    class Surrender
    {
        private Hand hand;

        @BeforeEach
        void beforeEach(){
            var card1= card(Rank.TEN);
            var card2 = card(Rank.FOUR);
            hand = new Hand(5, List.of(card1, card2));
            hand.takeAction(Action.SURRENDER, new TestDeckRevealer(List.of()));
        }

        @Test
        void sameHand(){
            assertEquals(14, hand.value().sum());
        }

        @Test
        void turnEnded(){
           assertTrue(hand.turnEnded());
        }

        @Test
        void surrendered(){
           assertTrue(hand.surrendered());
        }
    }
    
}
