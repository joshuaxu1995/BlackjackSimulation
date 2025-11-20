package org.jx.blackjackl;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.jx.blackjackl.Rank.ACE;

public class Session {

    private final DeckRevealer deck;
    private final List<Player> players;
    private final Dealer dealer;
    Map<String, Map<Outcome, Long>> outcomes;
    private final ConfigurationRules configurationRules;

    public Session(List<Player> players, ConfigurationRules configurationRules, DeckRevealer deck){
        this.deck = deck;
        this.players = players;
        ensurePlayersAreUnique(players);
        this.dealer = new Dealer(configurationRules.dealerHitsSoftSeventeen());
        this.outcomes = new HashMap<>();
        this.configurationRules = configurationRules;
    }

    private void ensurePlayersAreUnique(List<Player> players){
        Set<String> playerNames = new HashSet<>();
        for (var player: players){
            var playerName = player.name();
            if (playerNames.contains(playerName)){
                throw new IllegalArgumentException("Players cannot have two players with same name: " + playerName);
            }
            playerNames.add(playerName);
        }
    }


    void playRounds(long numberRounds){
        for (int i = 0; i < numberRounds; i++){
            playRound();
        }
    }

    void playRound(){
        initializeTable();
        var playersToPlayOutHand = checkForBlackjack();
        if (!playersToPlayOutHand.isEmpty()){
            var dealerShouldTakeAction = playersTakeAction(playersToPlayOutHand);
            if (dealerShouldTakeAction){
                dealer.playHand(deck, -1);
            }
            playOutRestOfHand(dealer.initialHand());
        }
        deck.replaceIfNecessary();
    }


    private boolean playersTakeAction(List<Player> playersToPlay) {
        var dealerShouldTakeAction = false;
        for (var player: playersToPlay){
            player.playHand(deck, dealer.showingCard());
            dealerShouldTakeAction |= !player.playableHands().isEmpty();
        }
        return dealerShouldTakeAction;
    }

    private List<Player> checkForBlackjack(){
        //TODO: This needs to be tested.
        Set<String> playersOutOfRunningDueToSuccessfulInsurance = new HashSet<>();
        if (dealer.showingCard() == ACE.value){
            var dealerHasBlackjack = dealer.initialHand().isBlackJack();
            for (var player: players){
                var playerChoseInsurance = player.chooseIfToTakeInsurance();
                var insuranceAmount = player.initialHand().betSize()/ 2;
                if (playerChoseInsurance){
                    if (dealerHasBlackjack){
                        player.subtractFromPayroll(insuranceAmount);
                        playersOutOfRunningDueToSuccessfulInsurance.add(player.name());
                        //TODO: Look into logging something for this?
                    } else{
                        player.subtractFromPayroll(insuranceAmount);
                    }
                    //TODO: Ensure all players are unique.
                }
            }
        }
        // var playOutHand = false;
        List<Player> playersToPlayOut = new ArrayList<>();
        for (var player: players){
            if (playersOutOfRunningDueToSuccessfulInsurance.contains(player.name())){
                continue;
            }
            var status = OutcomeComparison.bjComparison(dealer.initialHand(), player.initialHand());
            Optional<Outcome> outcomeMaybe = status.toOutcome();
            if (outcomeMaybe.isPresent()){
                if (status == BlackjackComparisonStatus.PLAYER_BLACKJACK){
                    player.addToPayroll((long) (player.initialHand().betSize() * configurationRules.blackjackPayout()));
                }
                else if (status == BlackjackComparisonStatus.DEALER_BLACKJACK){
                    player.subtractFromPayroll(player.initialHand().betSize());
                }
                incrementOutcome(outcomeMaybe.get(), player.name());
            } else{
                playersToPlayOut.add(player);
            }
        }
        return playersToPlayOut;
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

    private void playOutRestOfHand(Hand dealerHand) {
        for (var player: players){
            for (var hand: player.bustedHands){
                incrementOutcome(Outcome.DEALER_WIN_PLAYER_BUST, player.name());
                player.subtractFromPayroll(hand.betSize());
            }
            for (var hand: player.surrenderedHands){
                incrementOutcome(Outcome.DEALER_PARTIAL_WIN_SURRENDER, player.name());
                player.subtractFromPayroll(hand.betSize() / 2);
            }
            for (var hand: player.comparableHands()){
                Outcome compare = OutcomeComparison.noBjCompare(dealerHand, hand);
                switch (compare) {
                    case DEALER_WIN_FACEOFF -> player.subtractFromPayroll(hand.betSize());
                    case PLAYER_WIN_FACEOFF -> player.addToPayroll(hand.betSize());
                    case PUSH -> {}
                    case PLAYER_WIN_DEALER_BUST -> player.addToPayroll(hand.betSize());
                    default -> throw new IllegalStateException("cannot get here with value: " + compare);
                }
                incrementOutcome(compare, player.name());
            }
        }
    }


    private void incrementOutcome(Outcome compare, String playerName) {
        outcomes.putIfAbsent(playerName, new HashMap<>());
        var playerOutcomeMap = outcomes.get(playerName);
        playerOutcomeMap.put(compare, playerOutcomeMap.getOrDefault(compare, 0L) + 1);
    }
}
