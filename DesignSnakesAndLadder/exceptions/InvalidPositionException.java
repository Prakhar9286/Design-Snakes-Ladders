package CaseStudies.DesignSnakesAndLadder.exceptions;

public class InvalidPositionException extends Exception {
    public InvalidPositionException() {
        super("The position for the Board entities are not correct. Check and re-configure.");
    }
}
