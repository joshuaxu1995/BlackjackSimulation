package org.jx.blackjackl;

import java.awt.Desktop;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.jx.blackjackl.Hand;
import org.jx.blackjackl.Rank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.jx.blackjackl.Rank.ACE;
import static org.jx.blackjackl.Rank.TWO;
import static org.jx.blackjackl.shared.card;

public class BasicPlayerStrategyTest {


    private BasicCardStrategy strategy;
    
    private static Hand fiveHand(){
        return new Hand(5, List.of(card(Rank.TWO), card(Rank.THREE)));
    }

    private static Hand sixHand(){
        return new Hand(5, List.of(card(Rank.TWO), card(Rank.FOUR)));
    }

    private static Hand sevenHand(){
        return new Hand(5, List.of(card(Rank.TWO), card(Rank.FIVE)));
    }

    private static Hand eightHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.FIVE)));
    }

    private static Hand nineHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.SIX)));
    }

    private static Hand tenHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.SEVEN)));
    }

    private static Hand elevenHand(){
        return new Hand(5, List.of(card(Rank.THREE), card(Rank.EIGHT)));
    }

    private static Hand twelveHand(){
        return new Hand(5, List.of(card(Rank.FOUR), card(Rank.EIGHT)));
    }

    private static Hand thirteenHand(){
        return new Hand(5, List.of(card(Rank.FIVE), card(Rank.EIGHT)));
    }

    private static Hand fourteenHand(){
        return new Hand(5, List.of(card(Rank.FIVE), card(Rank.NINE)));
    }

    private static Hand fifteenHand(){
        return new Hand(5, List.of(card(Rank.SIX), card(Rank.NINE)));
    }

    private static Hand sixteenHand(){
        return new Hand(5, List.of(card(Rank.SIX), card(Rank.TEN)));
    }

    private static Hand seventeenHand(){
        return new Hand(5, List.of(card(Rank.SEVEN), card(Rank.TEN)));
    }

    private static Hand eighteenHand(){
        return new Hand(5, List.of(card(Rank.EIGHT), card(Rank.TEN)));
    }

    private static Hand nineteenHand(){
        return new Hand(5, List.of(card(Rank.NINE), card(Rank.TEN)));
    }

    private static Hand twentyHand(){
        return new Hand(5, List.of(card(Rank.JACK), card(Rank.TEN)));
    }

    private static Hand twentyOneHand(){
        return new Hand(5, List.of(card(Rank.SEVEN), card(Rank.TEN), card(Rank.FOUR)));
    }

    private static Hand splitHand(Rank rank){
        return new Hand(5, List.of(card(rank), card(rank)));
    }

    private static Hand acePairHand(Rank rank){
        return new Hand(5, List.of(card(ACE), card(rank)));
    }

    private static Hand aceTripletSum(int total){
        if (total < 14){
            throw new IllegalArgumentException("Total must be greater than 14");
        }
        if (total == 14){
            return new Hand(5, List.of(card(ACE), card(TWO), card(ACE)));
        }
        var diff = total - 11 - 2;
        return new Hand(5, List.of(card(ACE), card(TWO), card(Rank.fromInt(diff))));
    }
    
    @BeforeEach
    void beforeEach(){
        strategy = new BasicCardStrategy(false);
    }

    @Test
    void canHandleSingleDigitSums(){
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 2));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 3));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 4));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(),5));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(fiveHand(), 11));

        assertEquals(Action.HIT, strategy.getAction(sixHand(), 2));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 3));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 4));
        assertEquals(Action.HIT, strategy.getAction(sixHand(),5));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(sixHand(), 11));

        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 2));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 3));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 4));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(),5));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(sevenHand(), 11));

        assertEquals(Action.HIT, strategy.getAction(eightHand(), 2));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 3));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 4));
        assertEquals(Action.HIT, strategy.getAction(eightHand(),5));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(eightHand(), 11));
    }

    @Test
    void canHandleDoubleHeavyHands(){
        assertEquals(Action.HIT, strategy.getAction(nineHand(), 2));
        assertEquals(Action.DOUBLE, strategy.getAction(nineHand(), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(nineHand(), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(nineHand(),5));
        assertEquals(Action.DOUBLE, strategy.getAction(nineHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(nineHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(nineHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(nineHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(nineHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(nineHand(), 11));

        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 2));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(),5));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 6));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 7));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 8));
        assertEquals(Action.DOUBLE, strategy.getAction(tenHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(tenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(tenHand(), 11));

        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 2));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(),5));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 6));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 7));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 8));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 9));
        assertEquals(Action.DOUBLE, strategy.getAction(elevenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(elevenHand(), 11));
    }

    @Test
    void canStandBadHands(){
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 2));
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 3));
        assertEquals(Action.STAND, strategy.getAction(twelveHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(twelveHand(),5));
        assertEquals(Action.STAND, strategy.getAction(twelveHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(twelveHand(), 11));

        assertEquals(Action.STAND, strategy.getAction(thirteenHand(), 2));
        assertEquals(Action.STAND, strategy.getAction(thirteenHand(), 3));
        assertEquals(Action.STAND, strategy.getAction(thirteenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(thirteenHand(),5));
        assertEquals(Action.STAND, strategy.getAction(thirteenHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(thirteenHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(thirteenHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(thirteenHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(thirteenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(thirteenHand(), 11));

        assertEquals(Action.STAND, strategy.getAction(fourteenHand(), 2));
        assertEquals(Action.STAND, strategy.getAction(fourteenHand(), 3));
        assertEquals(Action.STAND, strategy.getAction(fourteenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(fourteenHand(),5));
        assertEquals(Action.STAND, strategy.getAction(fourteenHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(fourteenHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(fourteenHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(fourteenHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(fourteenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(fourteenHand(), 11));
        
        assertEquals(Action.STAND, strategy.getAction(fifteenHand(), 2));
        assertEquals(Action.STAND, strategy.getAction(fifteenHand(), 3));
        assertEquals(Action.STAND, strategy.getAction(fifteenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(fifteenHand(),5));
        assertEquals(Action.STAND, strategy.getAction(fifteenHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(fifteenHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(fifteenHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(fifteenHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(fifteenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(fifteenHand(), 11));

        assertEquals(Action.STAND, strategy.getAction(sixteenHand(), 2));
        assertEquals(Action.STAND, strategy.getAction(sixteenHand(), 3));
        assertEquals(Action.STAND, strategy.getAction(sixteenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(sixteenHand(),5));
        assertEquals(Action.STAND, strategy.getAction(sixteenHand(), 6));
        assertEquals(Action.HIT, strategy.getAction(sixteenHand(), 7));
        assertEquals(Action.HIT, strategy.getAction(sixteenHand(), 8));
        assertEquals(Action.HIT, strategy.getAction(sixteenHand(), 9));
        assertEquals(Action.HIT, strategy.getAction(sixteenHand(), 10));
        assertEquals(Action.HIT, strategy.getAction(sixteenHand(), 11));
    }

    @Test
    void shouldStandAllHigherHands(){
        assertEquals(Action.STAND, strategy.getAction(seventeenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(seventeenHand(), 10));
        assertEquals(Action.STAND, strategy.getAction(eighteenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(eighteenHand(), 10));
        assertEquals(Action.STAND, strategy.getAction(nineteenHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(nineteenHand(), 10));
        assertEquals(Action.STAND, strategy.getAction(twentyHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(twentyHand(), 10));
        assertEquals(Action.STAND, strategy.getAction(twentyOneHand(), 4));
        assertEquals(Action.STAND, strategy.getAction(twentyOneHand(), 10));
    }

    @Test
    void shouldAlwaysSplitEightsAces(){
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 6));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 7));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 8));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 9));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 10));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.EIGHT), 11));

        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 6));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 7));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 8));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 9));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 10));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.ACE), 11));
    }

    @Test
    void shouldNeverSplitTens(){
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 2));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 3));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 4));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN),5));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 6));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 7));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 8));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 9));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 10));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.TEN), 11));
    }

    @Test
    void canHandleOtherSplits(){
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.TWO), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.TWO), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.TWO), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.TWO),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.TWO), 6));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.TWO), 7));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.TWO), 8));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.TWO), 9));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.TWO), 10));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.TWO), 11));

        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.THREE), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.THREE), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.THREE), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.THREE),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.THREE), 6));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.THREE), 7));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.THREE), 8));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.THREE), 9));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.THREE), 10));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.THREE), 11));


        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 2));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 3));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.FOUR),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.FOUR), 6));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 7));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 8));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 9));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 10));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FOUR), 11));

        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 2));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE),5));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 6));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 7));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 8));
        assertEquals(Action.DOUBLE, strategy.getAction(splitHand(Rank.FIVE), 9));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FIVE), 10));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.FIVE), 11));

        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SIX), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SIX), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SIX), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SIX),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SIX), 6));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SIX), 7));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SIX), 8));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SIX), 9));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SIX), 10));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SIX), 11));

        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SEVEN), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SEVEN), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SEVEN), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SEVEN),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SEVEN), 6));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.SEVEN), 7));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SEVEN), 8));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SEVEN), 9));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SEVEN), 10));
        assertEquals(Action.HIT, strategy.getAction(splitHand(Rank.SEVEN), 11));

        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE), 2));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE), 3));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE), 4));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE),5));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE), 6));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.NINE), 7));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE), 8));
        assertEquals(Action.SPLIT, strategy.getAction(splitHand(Rank.NINE), 9));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.NINE), 10));
        assertEquals(Action.STAND, strategy.getAction(splitHand(Rank.NINE), 11));
    }

    @Test
    void canHandleAcePairHands(){
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 2));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 3));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.TWO),5));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.TWO), 6));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 7));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 8));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 9));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 10));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.TWO), 11));

        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 2));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 3));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.THREE),5));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.THREE), 6));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 7));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 8));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 9));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 10));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.THREE), 11));


        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 2));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.FOUR), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.FOUR),5));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.FOUR), 6));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 7));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 8));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 9));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 10));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FOUR), 11));

        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 2));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.FIVE), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.FIVE),5));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.FIVE), 6));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 7));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 8));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 9));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 10));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.FIVE), 11));

        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SIX), 2));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SIX), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SIX), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SIX),5));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SIX), 6));
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.SIX), 7));
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.SIX), 8));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SIX), 9));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SIX), 10));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SIX), 11));

        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SEVEN), 2));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SEVEN), 3));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SEVEN), 4));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SEVEN),5));
        assertEquals(Action.DOUBLE, strategy.getAction(acePairHand(Rank.SEVEN), 6));
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.SEVEN), 7));
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.SEVEN), 8));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SEVEN), 9));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SEVEN), 10));
        assertEquals(Action.HIT, strategy.getAction(acePairHand(Rank.SEVEN), 11));
    }

    @Test
    void shouldStandForHighAces(){
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.EIGHT), 2));
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.EIGHT), 11));

        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.NINE), 2));
        assertEquals(Action.STAND, strategy.getAction(acePairHand(Rank.NINE), 11));
    }

    @Test
    void aceTriplets(){
        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(14), 4));
        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(14), 10));

        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(15), 4));
        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(15), 10));

        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(16), 4));
        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(16), 10));

        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(17), 4));
        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(17), 10));

        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(18), 4));
        assertEquals(Action.HIT, strategy.getAction(aceTripletSum(18), 10));

        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(19), 4));
        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(19), 10));

        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(20), 4));
        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(20), 10));

        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(21), 4));
        assertEquals(Action.STAND, strategy.getAction(aceTripletSum(21), 10));
    }

    @Test 
    void canSurrenderOnSpecial16And15Cases(){
        strategy = new BasicCardStrategy(true);
        assertEquals(Action.SURRENDER, strategy.getAction(fifteenHand(), 10));
        assertEquals(Action.SURRENDER, strategy.getAction(sixteenHand(), 9));
        assertEquals(Action.SURRENDER, strategy.getAction(sixteenHand(), 10));
    }
}
