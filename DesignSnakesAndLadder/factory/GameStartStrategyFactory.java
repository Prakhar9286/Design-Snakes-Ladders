package CaseStudies.DesignSnakesAndLadder.factory;

import CaseStudies.DesignSnakesAndLadder.strategy.startGameStrategy.StartGame;
import CaseStudies.DesignSnakesAndLadder.strategy.startGameStrategy.StartGameStrategy;

public class GameStartStrategyFactory {

    public StartGameStrategy startGameStrategy() {
        return new StartGame();
    }
}
