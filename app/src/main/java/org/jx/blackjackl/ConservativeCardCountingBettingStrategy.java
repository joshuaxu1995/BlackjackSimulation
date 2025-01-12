package org.jx.blackjackl;

public class ConservativeCardCountingBettingStrategy implements BettingStrategy{
    
    private final int betBaseAmount;
    private final CardCounter cardCounter;
        
    public ConservativeCardCountingBettingStrategy(int betAmount, CardCounter cardCounter){
        this.cardCounter = cardCounter;
        this.betBaseAmount = betAmount;
    }

    @Override
    public double getBetAmount(){
        int trueCount = cardCounter.getTrueCount();
        if (trueCount < 1){
            return betBaseAmount;
        }
        return betBaseAmount * (trueCount + 1);
    }

}
