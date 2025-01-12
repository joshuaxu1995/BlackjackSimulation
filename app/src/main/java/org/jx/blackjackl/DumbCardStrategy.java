package org.jx.blackjackl;

public class DumbCardStrategy implements CardStrategy{
    @Override
    public Action getAction(Hand hand, int dealerNum){
        var ranks = hand.ranks();
        if (ranks.size() == 2 && ranks.getFirst() == ranks.getLast()){
            return Action.SPLIT;
        }
        var sum = hand.value().sum();
        if (sum >= 17){
            return Action.STAND;
        } else{
            return Action.HIT;
        }
    }

    @Override
    public boolean shouldTakeInsurance() {
        return false;
    }
}
