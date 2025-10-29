package CaseStudies.DesignSnakesAndLadder.strategy.makeMoveStrategy;

import CaseStudies.DesignSnakesAndLadder.models.BoardEntities;
import CaseStudies.DesignSnakesAndLadder.models.Player;

import java.util.HashMap;

public interface MakeMoveStrategy {
    int makeMove(int finalPosition, HashMap<Integer, BoardEntities> entities);
}
