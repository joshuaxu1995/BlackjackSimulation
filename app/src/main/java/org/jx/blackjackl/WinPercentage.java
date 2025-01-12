package org.jx.blackjackl;

public class WinPercentage {

    static double compute(double start, double end, double roundSize, double totalRounds){
        //TODO: Test
        var difference = (end - start) / roundSize;
        var evenAmount = (totalRounds - Math.abs(difference)) / 2;
        var wins = evenAmount;
        if (difference > 0){
            wins += difference;
        }
        return wins/ totalRounds;
    }
    
}
