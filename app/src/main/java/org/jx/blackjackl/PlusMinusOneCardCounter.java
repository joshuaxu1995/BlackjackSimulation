package org.jx.blackjackl;

import static org.jx.blackjackl.Rank.*;

public class PlusMinusOneCardCounter implements CardCounter{
    
    private int count;
    private final int numDecks;
    
    public PlusMinusOneCardCounter(int numDecks){
        this.numDecks = numDecks;
    }
    
    private static int cardCount(Card card){
        return switch(card.rank()){
            case TWO, THREE, FOUR, FIVE, SIX -> 1;
            case TEN, JACK, QUEEN, KING, ACE -> -1;
            default -> 0;
        };
    }

    @Override
    public void updateCount(Card card){
        count += cardCount(card);
    }
    
    @Override
    public int getTrueCount(){
        return Math.floorDiv(count, numDecks);
    }
    
    @Override
    public void resetCount(){
        count = 0;
    }
}
