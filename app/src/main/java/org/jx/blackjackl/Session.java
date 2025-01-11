package org.jx.blackjackl;

import java.util.List;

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

    void playRounds(long numberRounds){
        for (int i = 0; i < numberRounds; i++){
            playRound();
        }
    }

    void playRound(){
        initializeTable();
        var dealerShouldTakeAction = false;
        for (var player: players){
            dealerShouldTakeAction |= player.playHand(deck);
        }
        if (dealerShouldTakeAction){
            var dealerHand = dealer.playHand(deck);
            determineOutcome(dealerHand);
        }
        deck.replaceIfNecessary();
    }

    private void initializeTable() {
        for (var player: players){
            var hand = Hand.startingHand(player.getBetAmount(), deck.pullCard(), deck.pullCard());
            player.replaceHand(hand);
        }
        dealer.replaceHand(Hand.dealerStarthand(deck.pullCard(), deck.pullCard()));
    }

    private void determineOutcome(Hand dealerHand) {
        for (var player: players){
            for (var hand: player.hands()){
                if (compare(dealerHand, hand) == Outcome.DEALER_WIN){
                    player.subtractFromPayroll(hand.betSize());
                }
                else if (compare(dealerHand, hand) == Outcome.DEALER_WIN){
                    player.addToPayroll(hand.betSize());
                }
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
