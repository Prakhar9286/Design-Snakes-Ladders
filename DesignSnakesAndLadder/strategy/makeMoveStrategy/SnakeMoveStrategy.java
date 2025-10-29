package CaseStudies.DesignSnakesAndLadder.strategy.makeMoveStrategy;

import CaseStudies.DesignSnakesAndLadder.models.BoardEntities;

import java.util.HashMap;

public class SnakeMoveStrategy implements MakeMoveStrategy {

    @Override
    public int makeMove(int finalPosition, HashMap<Integer, BoardEntities> entities) {
        System.out.println("Ohh!! You encountered a Snake.");

        finalPosition = entities.get(finalPosition).getTo();
        return finalPosition;
    }
}
