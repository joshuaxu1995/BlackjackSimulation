package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CardCountingCardStrategy implements CardStrategy{

    private final boolean surrenderAllowed;
    private final CardCounter cardCounter;
    private List<Integer> trueCountValues;

    public CardCountingCardStrategy(boolean surrenderAllowed, CardCounter cardCounter){
        this.surrenderAllowed = surrenderAllowed;
        this.cardCounter = cardCounter;
        this.trueCountValues = new ArrayList<>();
    }

    @Override
    public boolean shouldTakeInsurance(){
        return cardCounter.getTrueCount() >= 3;
    }

    @Override
    public Action getAction(Hand hand, int dealerNum){
        var pair = new Pair(hand, dealerNum, surrenderAllowed);
        var count = cardCounter.getTrueCount();
        trueCountValues.add(count);
        // maybePrintDistribution();
        return Pair.cardCountingStrategyAction(pair, count);
    }

    //TODO: Remove all this distribution code.
    public void maybePrintDistribution(){
        if (trueCountValues.isEmpty()) {
            System.out.println("No true count values recorded.");
            return;
        }
        if (trueCountValues.size() != 955555){
            return;
        }
        
        List<Integer> sorted = new ArrayList<>(trueCountValues);
        Collections.sort(sorted);
        
        int size = sorted.size();
        int p10 = sorted.get(Math.min((int) Math.ceil(size * 0.10) - 1, size - 1));
        int p25 = sorted.get(Math.min((int) Math.ceil(size * 0.25) - 1, size - 1));
        int p50 = sorted.get(Math.min((int) Math.ceil(size * 0.50) - 1, size - 1));
        int p95 = sorted.get(Math.min((int) Math.ceil(size * 0.95) - 1, size - 1));
        int p99 = sorted.get(Math.min((int) Math.ceil(size * 0.99) - 1, size - 1));
        
        System.out.println("True Count Distribution:");
        System.out.println("  p10: " + p10);
        System.out.println("  p25: " + p25);
        System.out.println("  p50: " + p50);
        System.out.println("  p95: " + p95);
        System.out.println("  p99: " + p99);
    }
}
