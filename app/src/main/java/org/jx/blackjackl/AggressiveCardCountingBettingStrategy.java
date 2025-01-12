package org.jx.blackjackl;

public class AggressiveCardCountingBettingStrategy implements BettingStrategy{
    
    private final int betBaseAmount;
    private final CardCounter cardCounter;
        
    public AggressiveCardCountingBettingStrategy(int betAmount, CardCounter cardCounter){
        this.cardCounter = cardCounter;
        this.betBaseAmount = betAmount;
    }

    @Override
    public double getBetAmount(){
        int trueCount = cardCounter.getTrueCount();
        if (trueCount < 2){
            return betBaseAmount;
        }
        return betBaseAmount * 10;
    }
}

