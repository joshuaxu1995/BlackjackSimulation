package org.jx.blackjackl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jx.blackjackl.Session.Outcome;

public class Session {

    private Deck deck;
    private List<Player> players;
    private Dealer dealer;

    public Session(List<Player> players, Deck deck){
        this.deck = deck;
        this.players = players;
        this.dealer = new Dealer();
    }

    enum Outcome{
        PLAYER_WIN,
        PUSH,
        DEALER_WIN
    }

    void playRound(){
        for (var player: players){
            var hand = Hand.startingHand(player.getBetAmount(), deck.pullCard(), deck.pullCard());
            player.replaceHand(hand);
        }
        dealer.replaceHand(Hand.dealerStarthand(deck.pullCard(), deck.pullCard()));
        Map<String, List<Hand>> survivingPlayerHands = playerMakeDecisions();
        if (survivingPlayerHands.isEmpty()){
            var dealerHand = dealer.playHand(deck);
            determineOutcome(survivingPlayerHands, dealerHand);
        }
    }

    private Map<String, List<Hand>> playerMakeDecisions() {
        Map<String, List<Hand>> survivingPlayerHands = new HashMap<>();
        for (var player: players){
            var completedHands = player.playHand(deck);
            for (var completedHand: completedHands){
                if (!completedHand.busted()){
                    survivingPlayerHands.putIfAbsent(player.name(), new ArrayList<>());
                    survivingPlayerHands.get(player.name()).add(completedHand);
                } else{
                    player.subtractFromPayroll(completedHand.betSize());
                }
            }
        }
        return survivingPlayerHands;
    }

    private void determineOutcome(Map<String, List<Hand>> survivingPlayerHands, Hand dealerHand) {
        for (var name: survivingPlayerHands.keySet()){
            for (var hand: survivingPlayerHands.get(name)){
                if (compare(dealerHand, hand) == Outcome.DEALER_WIN){
                    getPlayerFromName(name).subtractFromPayroll(hand.betSize());
                }
                else if (compare(dealerHand, hand) == Outcome.DEALER_WIN){
                    getPlayerFromName(name).addToPayroll(hand.betSize());
                }
            }
        }
    }

    private Player getPlayerFromName(String name){
        for (var player: players){
            if (player.name().equals(name)){
                return player;
            }
        }
        throw new IllegalArgumentException();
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
