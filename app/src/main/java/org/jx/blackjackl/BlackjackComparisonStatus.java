package org.jx.blackjackl;

import java.util.Optional;

enum BlackjackComparisonStatus{
    PLAYER_BLACKJACK,
    DEALER_BLACKJACK,
    BOTH_BLACKJACK,
    NO_BLACKJACK;

    Optional<Outcome> toOutcome(){
        return switch(this){
            case PLAYER_BLACKJACK -> Optional.of(Outcome.PLAYER_BLACKJACK);
            case DEALER_BLACKJACK -> Optional.of(Outcome.DEALER_WIN_BLACKJACK);
            case BOTH_BLACKJACK -> Optional.of(Outcome.BOTH_BLACKJACK_PUSH);
            case NO_BLACKJACK -> Optional.empty();
        };
    }
}
