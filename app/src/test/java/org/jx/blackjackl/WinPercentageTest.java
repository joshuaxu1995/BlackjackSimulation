package org.jx.blackjackl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class WinPercentageTest {
    
    @Test
    void canComputeWinPercentageWhenLosing(){
        var start = 50;
        var end = 40;
        var roundSize = 1.0;
        var totalRounds = 100;
        var winPercentage = WinPercentage.compute(start, end, roundSize, totalRounds);
        assertEquals(winPercentage, 0.45);
    }

    @Test
    void canComputeWinPercentageWhenWinning(){
        var start = 50;
        var end = 70;
        var roundSize = 1.0;
        var totalRounds = 100;
        var winPercentage = WinPercentage.compute(start, end, roundSize, totalRounds);
        assertEquals(winPercentage, 0.6);
    }
}
