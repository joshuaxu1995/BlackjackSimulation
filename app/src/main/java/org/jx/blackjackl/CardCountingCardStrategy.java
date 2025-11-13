package org.jx.blackjackl;

public class CardCountingCardStrategy implements CardStrategy{

    private final boolean surrenderAllowed;
    private final CardCounter cardCounter;

    public CardCountingCardStrategy(boolean surrenderAllowed, CardCounter cardCounter){
        this.surrenderAllowed = surrenderAllowed;
        this.cardCounter = cardCounter;
    }

    @Override
    public boolean shouldTakeInsurance(){
        return cardCounter.getTrueCount() >= 3;
    }

    @Override
    public Action getAction(Hand hand, int dealerNum){
        return new Pair(hand, dealerNum, surrenderAllowed).toBasicStrategyAction();
    }
}
