package org.jx.blackjackl;

public class Dealer {

    private Hand hand;

    public void replaceHand(Hand hand){
        this.hand = hand;
    }

    public Action getAction(){
        var sum = hand.value().sum();
        if (sum >= 17){
            return Action.STAND;
        } else{
            return Action.HIT;
        }
    }
    
    public Hand playHand(Deck deck){
        while (true) { 
            //TODO: Account for blackjack.
            var action = getAction();
            hand.takeAction(action, deck);
            if (hand.turnEnded()){
                break;
            }   
        }
        return hand;
    }
}
