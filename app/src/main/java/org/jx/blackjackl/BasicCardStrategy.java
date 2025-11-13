package org.jx.blackjackl;

public class BasicCardStrategy implements CardStrategy{

    private final boolean surrenderAllowed;

    public BasicCardStrategy(boolean surrenderAllowed){
        this.surrenderAllowed = surrenderAllowed;
    }

    @Override
    public boolean shouldTakeInsurance(){
        return false;
    }

    @Override
    public Action getAction(Hand hand, int dealerNum){
        return new Pair(hand, dealerNum, surrenderAllowed).toBasicStrategyAction();
    }
}
