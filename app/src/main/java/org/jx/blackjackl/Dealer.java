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
    public boolean playHand(DeckRevealer deck, int dealerNum) {
        while (true) { 
            //TODO: Account for blackjack.
            var action = getAction();
            hand.takeAction(action, deck);
            if (hand.turnEnded()){
                break;
            }   
        }
        //TODO: Change signature?
        return false;
    }

    @Override
    public List<Hand> hands() {
        return List.of(hand);
    }

    @Override
    public long getBetAmount() {
        return -1L;
    }
}
