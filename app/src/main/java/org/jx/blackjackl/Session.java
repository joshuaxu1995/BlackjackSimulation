package org.jx.blackjackl;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Session {

    private DeckRevealer deck;
    private List<Player> players;
    private Dealer dealer;
    Map<Outcome, Long> outcomes;
    private ConfigurationRules configurationRules;

    public Session(List<Player> players, DeckRevealer deck){
        this(players, deck, ConfigurationRules.defaultRules());
    }
    
    public Session(List<Player> players, DeckRevealer deck, ConfigurationRules configurationRules){
        this.deck = deck;
        this.players = players;
        this.dealer = new Dealer(configurationRules.dealerHitsSoftSeventeen());
        this.outcomes = new HashMap<>();
        this.configurationRules = configurationRules;
    }

    public static void main(String[] args){
        var deckCount = 6;
        var deckPenetration = 0.8;
        int startingPayroll = 1_000_000;
        var player1 = new Player("Jimmy", startingPayroll, new BasicPlayerStrategy());
        var session = new Session(List.of(player1), Deck.initializeDeck(deckCount, deckPenetration),
            new ConfigurationRules(1.5, false));
        int numberRounds = 3_000_000;
        session.playRounds(numberRounds);
        System.out.println(player1.getPayroll() + " " + player1.handsPlayed + " " + player1.actionCounts
        );
        System.out.println(session.outcomes);
        System.out.println("Win percentage: " + session.winPercentage(startingPayroll, player1.getPayroll(), player1.getBetAmount(), numberRounds));
    }

    double winPercentage(double start, double end, double roundSize, double totalRounds){
        //TODO: Test
        var difference = (end - start) / roundSize;
        var evenAmount = (totalRounds - Math.abs(difference)) / 2;
        var wins = evenAmount;
        if (difference > 0){
            wins += difference;
        }
        return wins/ totalRounds;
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
            player.playHand(deck, dealer.showingCard());
            dealerShouldTakeAction |= !player.playableHands().isEmpty();
        }
        if (dealerShouldTakeAction){
            dealer.playHand(deck, -1);
        }
        determineOutcome(dealer.initialHand());
        deck.replaceIfNecessary();
    }

    private void initializeTable() {
        List<HandPlayer> handPlayers = new ArrayList<>(players);
        handPlayers.add(dealer);
        for (var player: handPlayers){
            var hand = Hand.firstCardToHand(player.getBetAmount(), deck.pullCard());
            player.replaceHand(hand);
        }
        for (var player: handPlayers){
            player.initialHand().addSecondHardToHand(deck.pullCard());
        }
    }

    private void determineOutcome(Hand dealerHand) {
        for (var player: players){
            for (var hand: player.bustedHands){
                outcomes.put(Outcome.DEALER_WIN, outcomes.getOrDefault(Outcome.DEALER_WIN, 0L) + 1);
                player.subtractFromPayroll(hand.betSize());
            }
            for (var hand: player.comparableHands()){
                Outcome compare = OutcomeComparison.compare(dealerHand, hand);
                switch (compare) {
                    case DEALER_WIN -> player.subtractFromPayroll(hand.betSize());
                    case PLAYER_WIN -> player.addToPayroll(hand.betSize());
                    case PLAYER_BLACKJACK -> player.addToPayroll((long) (hand.betSize() * configurationRules.blackjackPayout()));
                    case PUSH -> {}
                }
                outcomes.put(compare, outcomes.getOrDefault(compare, 0L) + 1);
            }
        }
    } 
}
