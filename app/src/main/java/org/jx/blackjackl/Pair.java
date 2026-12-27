package org.jx.blackjackl;
import java.util.Optional;

import org.jx.blackjackl.Hand.Type;

record Pair(Hand hand, int dealer, boolean surrenderAllowed){
    
    static Action toBasicStrategyAction(Pair pair){
        if (pair.hand.canAction(Action.SPLIT)){
            return new SplitPair(pair.hand.ranks().getFirst().value, pair.dealer, Optional.empty()).action();
        }
        var value = pair.hand.value();
        if (value.type() == Type.SOFT){
            if (pair.hand.ranks().size() == 2){
                var firstCard = pair.hand.ranks().getFirst().value;
                var secondCard = pair.hand.ranks().getLast().value;
                return new InitialAcesPair(Math.min(firstCard, secondCard), pair.dealer).action();
            } else{
                return new AceTripletHand(value.sum(), pair.dealer).action();
            }
        }
        if (pair.hand.ranks().size() == 2){
            return new HardPair(value.sum(), pair.dealer, pair.surrenderAllowed, Optional.empty()).action();
        } else{
            return new HardMoreThanPair(value.sum(), pair.dealer).action();
        }
    }


    static Action cardCountingStrategyAction(Pair pair, int trueCount){
        if (pair.hand.canAction(Action.SPLIT)){
            return new SplitPair(pair.hand.ranks().getFirst().value, pair.dealer, Optional.of(trueCount)).action();
        }
        var value = pair.hand.value();
        if (value.type() == Type.SOFT){
            if (pair.hand.ranks().size() == 2){
                var firstCard = pair.hand.ranks().getFirst().value;
                var secondCard = pair.hand.ranks().getLast().value;
                return new InitialAcesPair(Math.min(firstCard, secondCard), pair.dealer).action();
            } else{
                return new AceTripletHand(value.sum(), pair.dealer).action();
            }
        }
        var deviationAction = handleDeviationActionsBasedOffSum(value.sum(), pair.dealer, Optional.of(trueCount));
        if (deviationAction.isPresent()){
            return deviationAction.get();
        }
        if (pair.hand.ranks().size() == 2){
            return new HardPair(value.sum(), pair.dealer, pair.surrenderAllowed, Optional.of(trueCount)).action();
        } else{
            return new HardMoreThanPair(value.sum(), pair.dealer).action();
        }
    }


    private static Optional<Action> handleDeviationActionsBasedOffSum(int playerSum, int dealer, Optional<Integer> trueCount){
        if (playerSum == 16 && dealer == 10){
            if (countIsGreaterThanEqual(trueCount, 0)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 16 && dealer == 9){
            if (countIsGreaterThanEqual(trueCount, 5)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 15 && dealer == 10){
            if (countIsGreaterThanEqual(trueCount, 4)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 12 && dealer == 2){
            if (countIsGreaterThanEqual(trueCount,3)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 12 && dealer == 3){
            if (countIsGreaterThanEqual(trueCount,2)){
                return Optional.of(Action.STAND);
            }
        }
        if (playerSum == 12 && dealer == 4){
            if (countIsGreaterThanEqual(trueCount,0)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 12 && dealer == 5){
            if (countIsGreaterThanEqual(trueCount,-2)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 12 && dealer == 6){
            if (countIsGreaterThanEqual(trueCount,-1)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 13 && dealer == 2){
            if (countIsGreaterThanEqual(trueCount,-1)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        if (playerSum == 13 && dealer == 3){
            if (countIsGreaterThanEqual(trueCount,-2)){
                return Optional.of(Action.STAND);
            }
            return Optional.of(Action.HIT);
        }
        return Optional.empty();
    }



    private record HardPair(int playerSum, int dealer, boolean surrenderAllowed, Optional<Integer> trueCountOptional){
        Action action(){
            if (playerSum <= 8){
                return Action.HIT;
            }
            if (playerSum == 9){
                if (dealer >= 3 && dealer <= 6){
                    return Action.DOUBLE;
                }
                if (dealer == 2 && countIsGreaterThanEqual(trueCountOptional, 1)){
                    return Action.DOUBLE;
                }
                if (dealer == 7 && countIsGreaterThanEqual(trueCountOptional, 3)){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerSum == 10){
                if (dealer <= 9){
                    return Action.DOUBLE;
                }
                //TODO: TEST
                if (dealer == 10 && countIsGreaterThanEqual(trueCountOptional, 4)){
                    return Action.DOUBLE;
                }
                if (dealer == 11 && countIsGreaterThanEqual(trueCountOptional, 4)){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerSum == 11){
                if (dealer <= 10){
                    return Action.DOUBLE;
                }
                if (dealer == 11 && countIsGreaterThanEqual(trueCountOptional, 1)){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerSum == 12){
                if (dealer >= 4 && dealer <= 6){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerSum >= 13 && playerSum <= 16){
                if (dealer >= 2 && dealer <= 6){
                    return Action.STAND;
                }
                if (this.surrenderAllowed){
                    if (playerSum == 16 && dealer >= 9 && dealer <= 11){
                        return Action.SURRENDER;
                    }
                    if (playerSum == 15 && dealer == 10){
                        return Action.SURRENDER;
                    }
                }
                return Action.HIT;
            }
            if (playerSum >= 17 && playerSum <= 21){
                return Action.STAND;
            }
            throw new IllegalArgumentException();
        }
    }

    private record HardMoreThanPair(int playerSum, int dealer){
        Action action(){
            if (playerSum <= 8){
                return Action.HIT;
            }
            if (playerSum == 9){
                return Action.HIT;
            }
            if (playerSum == 10){
                return Action.HIT;
            }
            if (playerSum == 11){
                return Action.HIT;
            }
            if (playerSum == 12){
                if (dealer >= 4 && dealer <= 6){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerSum >= 13 && playerSum <= 16){
                if (dealer >= 2 && dealer <= 6){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerSum >= 17 && playerSum <= 21){
                return Action.STAND;
            }
            throw new IllegalArgumentException();
        }
    }

    private record InitialAcesPair(int playerNum, int dealerNum) {
        Action action(){
            if (playerNum == 2 || playerNum == 3){
                if (dealerNum >= 5 && dealerNum <= 6){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerNum == 4 || playerNum == 5){
                if (dealerNum >= 4 && dealerNum <= 6){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            if (playerNum == 6 || playerNum == 7){
                if (dealerNum >= 3 && dealerNum <= 6){
                    return Action.DOUBLE;
                }
                if (playerNum == 7 && (dealerNum == 2 || dealerNum == 7 || dealerNum == 8)){
                    return Action.STAND;
                }
                return Action.HIT;
            }
            if (playerNum >= 8 && playerNum <= 11){
                return Action.STAND;
            }
            System.out.println("Illegal card: " + playerNum);
            throw new IllegalArgumentException();
        }
    }

    private record AceTripletHand(int sum, int dealerNum){
        Action action(){
            if (sum <= 17){
                return Action.HIT;
            }
            if (sum == 18){
                if (dealerNum >= 9){
                    return Action.HIT;
                }
                return Action.STAND;
            }
            if (sum >= 19){
                return Action.STAND;
            }
            throw new IllegalArgumentException();
        }
    }

    private static boolean countIsGreaterThanEqual(Optional<Integer> count, int threshold){
        return count.isPresent() && count.get() >= threshold;
    }

    private static boolean countIsLessThanEqual(Optional<Integer> count, int threshold){
        return count.isPresent() && count.get() <= threshold;
    }

    private record SplitPair(int playerNum, int dealerNum, Optional<Integer> cardCount){
        Action action(){
            if (playerNum == 11 || playerNum == 8){
                return Action.SPLIT;
            }
            if (playerNum == 10){
                if  (dealerNum == 4 && countIsGreaterThanEqual(cardCount, 6)){   
                    return Action.SPLIT;
                }
                if  (dealerNum == 5 && countIsGreaterThanEqual(cardCount, 5)){       
                    return Action.SPLIT;
                }
                if  (dealerNum == 6 && countIsGreaterThanEqual(cardCount, 4)){   
                    return Action.SPLIT;
                }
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
                if (dealerNum >= 5 && dealerNum <= 6){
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
                if (dealerNum >= 2 && dealerNum <= 9){
                    return Action.DOUBLE;
                }
                return Action.HIT;
            }
            throw new IllegalArgumentException();
        }
    }
}
