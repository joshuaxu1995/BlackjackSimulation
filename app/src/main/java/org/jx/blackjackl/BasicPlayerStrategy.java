package org.jx.blackjackl;

import org.jx.blackjackl.Hand.Type;

public class BasicPlayerStrategy implements PlayerStrategy{
    @Override
    public Action getAction(Hand hand){
        var ranks = hand.ranks();
        if (ranks.size() == 2 && ranks.getFirst() == ranks.getLast()){
            return Action.SPLIT;
        }
        var sum = hand.value().sum();
        if (sum >= 17){
            return Action.STAND;
        } else{
            return Action.HIT;
        }
    }
    record Pair(Hand hand, int dealer){
        Action toAction(){
            if (hand.canSplit()){
                return new SplitPair(hand.ranks().getFirst().value, dealer).action();
            }
            var value = hand.value();
            if (value.type() == Type.SOFT){
                var firstCard = hand.ranks().getFirst().value;
                var secondCard = hand.ranks().getLast().value;
                return new AcesPair(Math.min(firstCard, secondCard), dealer).action();
            } 
            return new HardPair(value.sum(), dealer).action();
        }
    }

    record HardPair(int playerSum, int dealer){
        Action action(){
            if (playerSum <= 8){
                return Action.HIT;
            }
            if (playerSum == 9){
                if (3 <= dealer && dealer <= 6){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerSum == 10){
                if (dealer <= 9){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerSum == 11){
                if (dealer <= 10){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerSum == 12){
                if (3 <= dealer && dealer <= 6){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerSum <= 13 && playerSum <= 16){
                if (2 <= dealer && dealer <= 6){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerSum <= 17 && playerSum <= 21){
                return Action.STAND;
            }
            throw new IllegalArgumentException();
        }
    }
    
    record AcesPair(int playerNum, int dealerNum) {
        private Action action(){
            if (playerNum == 2 || playerNum == 3){
                if (dealerNum <= 5 && dealerNum <= 6){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerNum == 4 || playerNum == 5){
                if (dealerNum <= 4 && dealerNum <= 6){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerNum == 6 || playerNum == 7){
                if (dealerNum <= 5 && dealerNum <= 6){
                    return Action.DOUBLE;
                }
                if (dealerNum <= 7 && dealerNum <= 8){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerNum <= 8 && playerNum <= 11){
                return Action.STAND;
            }
            throw new IllegalArgumentException();
        }
    }
    

    record SplitPair(int playerNum, int dealerNum){
        Action action(){
            if (playerNum == 11 || playerNum == 8){
                return Action.SPLIT;
            }
            if (playerNum == 10){
                return Action.STAND;
            }
            if (playerNum == 2 || playerNum == 3 || playerNum == 7){
                if (dealerNum <= 7){
                    return Action.SPLIT;
                }
                return Action.HIT;
            }
            if (playerNum == 6) {
                if (dealerNum <= 6){
                    return Action.SPLIT;
                }
                return Action.HIT;
            }
            if (playerNum == 4) {
                if (dealerNum <= 5 && dealerNum != 6){
                    return Action.SPLIT;
                }
                return Action.HIT;
            }
            if (playerNum == 9) {
                if (dealerNum <= 9 && dealerNum != 7){
                    return Action.SPLIT;
                }
                return Action.STAND;
            }
            if (playerNum == 5) {
                if (dealerNum <= 2 && dealerNum != 9){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            throw new IllegalArgumentException();
        }
    }

    
}