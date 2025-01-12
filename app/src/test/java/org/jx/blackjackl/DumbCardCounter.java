package org.jx.blackjackl;

class DumbCardCounter implements CardCounter {
    private int count;
    
    @Override
    public void updateCount(Card card) {
        if (card.rank().value == 10){
            count--;
        } else{
            count++;
        }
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