package org.jx.blackjackl;

public class Statistics {

    private Statistics() {}

    static double winRatio(double start, double end, double roundSize, double totalRounds){
        var difference = (end - start) / roundSize;
        var evenAmount = (totalRounds - Math.abs(difference)) / 2;
        var wins = evenAmount;
        if (difference > 0){
            wins += difference;
        }
        return wins/ totalRounds;
    }

    static double houseEdge(double start, double end, double roundSize, double totalRounds){
        var difference = (end - start);
        return difference / (roundSize * totalRounds);
    }

    static double moneyWonPerHour(double start, double end, double roundSize, double totalRounds, int roundsPerHour){
        var difference = (end - start) ;
        var hoursPlayed = totalRounds / roundsPerHour;
        return difference / hoursPlayed;
    }

}
