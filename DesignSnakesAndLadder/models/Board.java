package CaseStudies.DesignSnakesAndLadder.models;

import CaseStudies.DesignSnakesAndLadder.strategy.makeMoveStrategy.LadderMoveStrategy;
import CaseStudies.DesignSnakesAndLadder.strategy.makeMoveStrategy.SnakeMoveStrategy;

import java.util.HashMap;

public class Board {
    private int dimension;
    private HashMap<Integer, BoardEntities> entities;

    public HashMap<Integer, BoardEntities> getEntities() {
        return entities;
    }

    public Board(int dimension, HashMap<Integer, BoardEntities> boardEntities) {
        this.dimension = dimension;
        this.entities = boardEntities;
    }

    public Boolean getEntity(int position) {
        return this.entities.containsKey(position);
    }

    public Type getTypeofEntity(int position) {
        return this.entities.get(position).getType();
    }

    public int findFinalPositionBasedOnEntity(int position, Type type) {
        int finalPosition = position;

        if(type == Type.SNAKE) {
            SnakeMoveStrategy snakeMoveStrategy = new SnakeMoveStrategy();
            finalPosition = snakeMoveStrategy.makeMove(position, this.entities);
        } else if(type == Type.LADDER) {
            LadderMoveStrategy ladderMoveStrategy = new LadderMoveStrategy();
            finalPosition = ladderMoveStrategy.makeMove(position, this.entities);
        }

        return finalPosition;
    }

    public int getDimension() {
        return dimension;
    }
}
