package org.jx.blackjackl;

import java.util.List;

public class Dealer implements HandPlayer{

    private Hand hand;

    @Override
    public void replaceHand(Hand hand){
        this.hand = hand;
    }

    public int showingCard(){
        return hand.ranks().getFirst().value;
    }

    private Action getAction(){
        var sum = hand.value().sum();
        if (sum >= 17){
            return Action.STAND;
        } else{
            return Action.HIT;
        }
    }

    @Override
    public void playHand(DeckRevealer deck, int dealerNum) {
        while (true) { 
            var action = getAction();
            hand.takeAction(action, deck);
            if (hand.turnEnded()){
                break;
            }   
        }
    }

    @Override
    public Hand initialHand() {
        return hand;
    }

    @Override
    public double getBetAmount() {
        return -1L;
    }
}
