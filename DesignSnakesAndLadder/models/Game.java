package CaseStudies.DesignSnakesAndLadder.models;

import CaseStudies.DesignSnakesAndLadder.factory.GameStartStrategyFactory;
import CaseStudies.DesignSnakesAndLadder.strategy.makeMoveStrategy.MakeMoveStrategy;
import CaseStudies.DesignSnakesAndLadder.strategy.startGameStrategy.StartGameStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private int maxNumberOfPegs;
    private GameStatus gameStatus;
    private MakeMoveStrategy makeMoveStrategy;
    private StartGameStrategy startGameStrategy;
    private Dice dice;
    private int lastPlayerMovedIndex;
    private List<String> winners;

    public Game() {
        this.players = new ArrayList<>();
        this.winners = new ArrayList<>();
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.lastPlayerMovedIndex = -1;
        this.startGameStrategy = new GameStartStrategyFactory().startGameStrategy();
    }

    public void makeMove() {
        lastPlayerMovedIndex += 1;
        lastPlayerMovedIndex = (lastPlayerMovedIndex)%players.size();

        Player currentPlayer = this.players.get(lastPlayerMovedIndex);
        if(currentPlayer.getStatus() == Status.WON) {
            return;
        }

        takeTurn(currentPlayer);

        if(this.winners.size() == players.size()-1) {
            System.out.println("The Game is finished");
            gameStatus = GameStatus.COMPLETED;
            System.out.println("The winners are : ");
        }
    }

    public void takeTurn(Player currentPlayer) {
        int diceCount = dice.roll();

        if(this.players.get(this.lastPlayerMovedIndex).getStatus().equals(Status.LOCKED)) {
            if(!this.startGameStrategy.canUnlock(diceCount)) {
                System.out.println("Number on dice is : " + diceCount + ". Hii " + currentPlayer.getName() +
                        " you're locked. Try another move to start the game.");
                System.out.println("");
                return;
            } else {
                this.players.get(this.lastPlayerMovedIndex).setStatus(Status.UN_LOCKED);
                System.out.println("");
                System.out.println("Number on dice is : " + diceCount + ". Congratulations " + currentPlayer.getName() + " !!! You are finally unlocked.");
            }
        }

        int currentPosition = currentPlayer.getPegPosition();
        int newPosition = currentPosition + diceCount;

        if(newPosition > board.getDimension()) {
            System.out.println("Number on dice is : " + diceCount + ". This move is not allowed " + currentPlayer.getName() +
                    ". You need to land exactly on the board!!!");
            return;
        }

        System.out.println("Number on dice : " + diceCount + ". The position of Player " + currentPlayer.getName() + " is : " + newPosition);

        if(newPosition == this.board.getDimension()) {
            System.out.println("Number on the dice was " + diceCount + ". The Name of winning Player is : " + currentPlayer.getName() + " & position is : " + newPosition);
            currentPlayer.setPegPosition(newPosition);
            winners.add(currentPlayer.getName());
            currentPlayer.setStatus(Status.WON);
            return;
        }

        if(this.board.getEntity(newPosition)) {
            newPosition = board.findFinalPositionBasedOnEntity(newPosition, this.board.getTypeofEntity(newPosition));
        }

        currentPlayer.setPegPosition(newPosition);
        System.out.println("Number on dice is : " + diceCount + ". The new position of Player " + currentPlayer.getName() + " is : " + newPosition);

        if(diceCount == 6) {
            System.out.println("Great you got a 6. You will get another chance.");
            System.out.println("");
            takeTurn(currentPlayer);
        }

        System.out.println("");
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public static Builder create() {
        return new Builder();
    }

    public void printNameOfWinners() {
        int i = 0;
        for(String winner : winners) {
            i++;
            System.out.println(winner + " is the " + i + "st winner");
        }
    }

    public static class Builder {
        private Board board;
        private List<Player> players;
        private int maxNumberOfPegs;
        private Dice dice;

        public Builder setBoard(int dimension, HashMap<Integer, BoardEntities> entities) {
            this.board = new Board(dimension, entities);
            return this;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder setMaxNumberOfPegs(int maxNumberOfPegs) {
            this.maxNumberOfPegs = maxNumberOfPegs;
            return this;
        }

        public Builder setDice(Dice dice) {
            this.dice = dice;
            return this;
        }

        public Game build() {
            Game game = new Game();

            game.board = this.board;
            game.players = this.players;
            game.maxNumberOfPegs = this.maxNumberOfPegs;
            game.dice = this.dice;

            return game;
        }

    }



}
