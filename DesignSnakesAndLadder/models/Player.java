package CaseStudies.DesignSnakesAndLadder.models;

public class Player {
    private int pegPosition;
    private String name;
    private Status status;


    public Player(String name) {
        this.pegPosition = 0;
        this.name = name;
        this.status = Status.LOCKED;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getPegPosition() {
        return pegPosition;
    }

    public void setPegPosition(int pegPosition) {
        this.pegPosition = pegPosition;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
