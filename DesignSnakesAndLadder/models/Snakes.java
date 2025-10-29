package CaseStudies.DesignSnakesAndLadder.models;

import CaseStudies.DesignSnakesAndLadder.exceptions.InvalidPositionException;

public class Snakes extends BoardEntities {
    public Snakes(Type type, int from, int to) throws InvalidPositionException {
        super(type, from, to);

        if(from <= to) {
            throw new InvalidPositionException();
        }
    }
}
