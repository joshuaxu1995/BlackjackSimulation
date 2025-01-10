package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    void playRound(){
        Map<String, List<Hand>> playerHands = new HashMap<>();
        for (var player: players){
            var hand = Hand.startingHand(player.getBetAmount(), deck.dealCard().card(), deck.dealCard().card());
            playerHands.put(player.name(), new ArrayList<>(List.of(hand)));
        }
        for (var player: players){
            for (var hand: playerHands.get(player)){
                var action = player.getAction(hand);
            }
        }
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
