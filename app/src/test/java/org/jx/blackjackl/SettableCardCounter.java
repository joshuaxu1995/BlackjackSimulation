package org.jx.blackjackl;

public class SettableCardCounter implements CardCounter {
    public int count;
    
    @Override
    public void updateCount(Card card) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public int getTrueCount() {
        return count;
    }

    @Override
    public void resetCount() {
        count = 0;
    }
}
