package org.jx.blackjackl;

public class CardCountingBettingStrategy {
    
    private int betBaseAmount;
    
    public CardCountingBettingStrategy(int betAmount){
        this.betBaseAmount = betAmount;
    }

    public double getBetAmount(int count){

        
        return betBaseAmount * (count + 1);
    }

}
