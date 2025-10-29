package CaseStudies.DesignSnakesAndLadder.strategy.startGameStrategy;

import CaseStudies.DesignSnakesAndLadder.models.Board;

public class StartGame implements StartGameStrategy {

    @Override
    public Boolean canUnlock(int diceRoll) {
        return (diceRoll == 1 || diceRoll == 6 || diceRoll == 3);
    }
}
