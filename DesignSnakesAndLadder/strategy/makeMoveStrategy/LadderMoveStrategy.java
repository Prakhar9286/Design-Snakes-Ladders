package CaseStudies.DesignSnakesAndLadder.strategy.makeMoveStrategy;

import CaseStudies.DesignSnakesAndLadder.models.BoardEntities;
import CaseStudies.DesignSnakesAndLadder.models.Player;

import java.util.HashMap;

public class LadderMoveStrategy implements MakeMoveStrategy {

    @Override
    public int makeMove(int finalPosition, HashMap<Integer, BoardEntities> entities) {
        System.out.println("Great!! You got a Ladder.");

        finalPosition = entities.get(finalPosition).getTo();
        return finalPosition;
    }
}
