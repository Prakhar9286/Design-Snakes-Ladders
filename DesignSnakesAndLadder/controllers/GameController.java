package CaseStudies.DesignSnakesAndLadder.controllers;

import CaseStudies.DesignSnakesAndLadder.models.*;

import java.util.List;

public class GameController {

    public Game createGame(Board board, List<Player> players, int maximumNumberOfPegs, Dice dice) {
        Game game = null;

        try {
            game = Game.create()
                    .setBoard(board.getDimension(), board.getEntities())
                    .setDice(dice)
                    .setPlayers(players)
                    .setMaxNumberOfPegs(maximumNumberOfPegs)
                    .build();
        } catch(Exception exception) {
            System.out.println("We did something wrong");
            exception.printStackTrace();
        }

        return game;
    }

    public GameStatus getGameStatus(Game game) {
        return game.getGameStatus();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }
//
//    public void printPositionsOfEachPlayer(Game game) {
//        game.printPositions();
//    }

    public void printNameOfWinners(Game game) {
        game.printNameOfWinners();
    }
}
