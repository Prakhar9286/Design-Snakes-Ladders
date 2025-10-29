package CaseStudies.DesignSnakesAndLadder.models;

public class Dice {
    private int maxNumberOnDice;

    public Dice(int maxNumberOnDice) {
        this.maxNumberOnDice = maxNumberOnDice;
    }

    public int roll() {
        return (int) ((Math.random() * maxNumberOnDice) + 1);
    }
}
