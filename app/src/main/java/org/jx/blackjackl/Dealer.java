package org.jx.blackjackl;

import java.util.List;

import org.jx.blackjackl.Hand.Type;
import org.jx.blackjackl.Hand.Value;

public class Dealer implements HandPlayer{

    private final boolean dealerHitsSoftSeventeen;
    
    public Dealer(boolean dealerHitsSoftSeventeen){
        this.dealerHitsSoftSeventeen = dealerHitsSoftSeventeen;
    }

    private Hand hand;

    @Override
    public void replaceHand(Hand hand){
        this.hand = hand;
    }

    public int showingCard(){
        return hand.ranks().getFirst().value;
    }

    private Action getAction(){
        var value = hand.value();
        var sum = value.sum();
        if (sum > 17){
            return Action.STAND;
        }
        if (sum == 17){
            if (value.type() == Type.SOFT){
                if (dealerHitsSoftSeventeen){
                    return Action.HIT;
                }
                return Action.STAND;
            }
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
