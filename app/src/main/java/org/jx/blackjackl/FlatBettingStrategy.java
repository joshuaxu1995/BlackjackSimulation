package org.jx.blackjackl;

public class FlatBettingStrategy implements BettingStrategy{
    private final int betAmount;

    public FlatBettingStrategy(int betAmount){
        this.betAmount = betAmount;
    }

    @Override
    public double getBetAmount(){
        return betAmount;
    }
}
