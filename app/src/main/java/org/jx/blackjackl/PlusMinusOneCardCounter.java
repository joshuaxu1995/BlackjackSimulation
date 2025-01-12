package org.jx.blackjackl;

import static org.jx.blackjackl.Rank.*;

public class PlusMinusOneCardCounter implements CardCounter{
    
    private int count;
    private final int numDecks;
    private int cardsSeen;
    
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
        cardsSeen++;
    }

    private int remainingNumberDecks(){
        return Math.ceilDiv((numDecks * 52 - cardsSeen), 52);
    }
    
    @Override
    public int getTrueCount(){
        return Math.floorDiv(count, remainingNumberDecks());
    }
    
    @Override
    public void resetCount(){
        cardsSeen = 0;
        count = 0;
    }
}
