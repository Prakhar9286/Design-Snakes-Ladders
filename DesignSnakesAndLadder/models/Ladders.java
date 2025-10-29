package CaseStudies.DesignSnakesAndLadder.models;

import CaseStudies.DesignSnakesAndLadder.exceptions.InvalidPositionException;

public class Ladders extends BoardEntities {
    public Ladders(Type type, int from, int to) throws InvalidPositionException {
        super(type, from, to);
        if(from >= to) {
            throw new InvalidPositionException();
        }
    }
}
