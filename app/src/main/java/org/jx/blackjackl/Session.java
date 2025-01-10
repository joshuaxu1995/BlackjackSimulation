package org.jx.blackjackl;

import java.util.List;

public class Session {

    private Deck deck;
    private Hand dealerHand;
    private List<Player> players;

    public Session(List<Player> players, Deck deck){
        this.deck = deck;
        this.players = players;
    }

    enum Outcome{
        PLAYER_WIN,
        PUSH,
        DEALER_WIN
    }

    static Outcome compare(Hand dealerHand, Hand playerHand){
        if (playerHand.isBlackJack() || dealerHand.isBlackJack()){
            if (playerHand.isBlackJack() && dealerHand.isBlackJack()){
                return Outcome.PUSH;
            } else if (playerHand.isBlackJack()){
                return Outcome.PLAYER_WIN;
            } else{
                return Outcome.DEALER_WIN;
            }
        }
        var playerValue = playerHand.value().sum();
        var dealerValue = dealerHand.value().sum();
        if (playerValue > dealerValue){
            return Outcome.PLAYER_WIN;
        } else if (playerValue < dealerValue){
            return Outcome.DEALER_WIN;
        }
        return Outcome.PUSH;
    } 
}
