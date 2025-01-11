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
    private Map<Outcome, Long> outcomes;

    public Session(List<Player> players, Deck deck){
        this.deck = deck;
        this.players = players;
        this.dealer = new Dealer();
        this.outcomes = new HashMap<>();
    }

    enum Outcome{
        PLAYER_BLACKJACK,
        PLAYER_WIN,
        PUSH,
        DEALER_WIN
    }

    public static void main(String[] args){
        var deckCount = 6;
        var deckPenetration = 0.8;
        var player1 = new Player("Jimmy", 1_000_000, new BasicPlayerStrategy());
        var session = new Session(List.of(player1), Deck.initializeDeck(deckCount, deckPenetration));
        session.playRounds(3_000_000);
        System.out.println(player1.getPayroll() + " " + player1.handsPlayed + " " + player1.actionCounts
        );
        System.out.println(session.outcomes);
    }

    void playRounds(long numberRounds){
        for (int i = 0; i < numberRounds; i++){
            playRound();
        }
    }

    void playRound(){
        initializeTable();
        var dealerShouldTakeAction = false;
        for (HandPlayer player: players){
            dealerShouldTakeAction |= player.playHand(deck, dealer.showingCard());
        }
        if (dealerShouldTakeAction){
            dealer.playHand(deck, -1);
            determineOutcome(dealer.hands().get(0));
        }
        deck.replaceIfNecessary();
    }

    private void initializeTable() {
        List<HandPlayer> handPlayers = new ArrayList<>(players);
        handPlayers.add(dealer);
        for (var player: handPlayers){
            var hand = Hand.firstCardToHand(player.getBetAmount(), deck.pullCard());
            player.replaceHand(hand);
            hand.addSecondHardToHand(deck.pullCard());
        }
    }

    private void determineOutcome(Hand dealerHand) {
        for (var player: players){
            for (var hand: player.bustedHands){
                outcomes.put(Outcome.DEALER_WIN, outcomes.getOrDefault(Outcome.DEALER_WIN, 0L) + 1);
                player.subtractFromPayroll(hand.betSize());
            }
            for (var hand: player.hands()){
                Outcome compare = compare(dealerHand, hand);
                switch (compare) {
                    case DEALER_WIN -> player.subtractFromPayroll(hand.betSize());
                    case PLAYER_WIN -> player.addToPayroll(hand.betSize());
                    case PLAYER_BLACKJACK -> player.addToPayroll((long) (hand.betSize() * 1.5));
                    case PUSH -> {}
                }
                outcomes.put(compare, outcomes.getOrDefault(compare, 0L) + 1);
            }
        }
    }

    static Outcome compare(Hand dealerHand, Hand playerHand){
        // System.out.println("Dealer: " + dealerHand + " and player: " + playerHand);
        if (dealerHand.busted()){
            return Outcome.PLAYER_WIN;
        }
        if (playerHand.isBlackJack() || dealerHand.isBlackJack()){
            if (playerHand.isBlackJack() && dealerHand.isBlackJack()){
                return Outcome.PUSH;
            } else if (playerHand.isBlackJack()){
                return Outcome.PLAYER_BLACKJACK;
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
