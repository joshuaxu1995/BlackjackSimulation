package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class StatisticsTest {
    
    @Test
    void canComputeWinPercentageWhenLosing(){
        var start = 50;
        var end = 40;
        var roundSize = 1.0;
        var totalRounds = 100;
        var winPercentage = Statistics.winRatio(start, end, roundSize, totalRounds);
        assertEquals(winPercentage, 0.45);
    }

    @Test
    void canComputeWinPercentageWhenWinning(){
        var start = 50;
        var end = 70;
        var roundSize = 1.0;
        var totalRounds = 100;
        var winPercentage = Statistics.winRatio(start, end, roundSize, totalRounds);
        assertEquals(winPercentage, 0.6);
    }

    @Test
    void canComputeHouseEdgeIfLost(){
        var start = 50;
        var end = 40;
        var roundSize = 1.0;
        var totalRounds = 100;
        var winPercentage = Statistics.houseEdge(start, end, roundSize, totalRounds);
        assertEquals(winPercentage, -0.1);
    }

    @Test
    void canComputeHouseEdgeIfWon(){
        var start = 50;
        var end = 90;
        var roundSize = 1.0;
        var totalRounds = 100;
        var winPercentage = Statistics.houseEdge(start, end, roundSize, totalRounds);
        assertEquals(winPercentage, 0.4);
    }

    @Test
    void canComputeMoneyPerHour(){
        var start = 50;
        var end = 100;
        var roundSize = 1.0;
        var totalRounds = 200;
        var moneyWonPerHour = Statistics.moneyWonPerHour(start, end, roundSize, totalRounds, 100);
        assertEquals(moneyWonPerHour, 25);
    }
}
