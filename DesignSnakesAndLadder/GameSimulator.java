package CaseStudies.DesignSnakesAndLadder;

import CaseStudies.DesignSnakesAndLadder.controllers.GameController;
import CaseStudies.DesignSnakesAndLadder.exceptions.InvalidPositionException;
import CaseStudies.DesignSnakesAndLadder.models.*;
import CaseStudies.DesignSnakesAndLadder.models.Game;


import java.util.HashMap;
import java.util.List;

public class GameSimulator {
    public static void main(String[] args) throws InvalidPositionException {
        int dimension = 20;

//        HashMap<Integer, BoardEntities> boardEntitiesHashMap = new HashMap<>();
//        boardEntitiesHashMap.put(17, new Snakes(Type.SNAKE, 17, 7));
//        boardEntitiesHashMap.put(54, new Snakes(Type.SNAKE, 54, 34));
//        boardEntitiesHashMap.put(62, new Snakes(Type.SNAKE, 62, 19));
//        boardEntitiesHashMap.put(98, new Snakes(Type.SNAKE, 98, 79));
//        boardEntitiesHashMap.put(3, new Ladders(Type.LADDER, 3, 38));
//        boardEntitiesHashMap.put(24, new Ladders(Type.LADDER, 24, 33));
//        boardEntitiesHashMap.put(42, new Ladders(Type.LADDER, 42, 93));
//        boardEntitiesHashMap.put(72, new Ladders(Type.LADDER, 72, 84));
        HashMap<Integer, BoardEntities> boardEntitiesHashMap = new HashMap<>();
        boardEntitiesHashMap.put(17, new Snakes(Type.SNAKE, 16, 9));
        boardEntitiesHashMap.put(54, new Snakes(Type.SNAKE, 11, 4));
        boardEntitiesHashMap.put(3, new Ladders(Type.LADDER, 6, 18));
        boardEntitiesHashMap.put(24, new Ladders(Type.LADDER, 2, 14));


        CaseStudies.DesignSnakesAndLadder.models.Board board = new CaseStudies.DesignSnakesAndLadder.models.Board(dimension, boardEntitiesHashMap);

//        List<CaseStudies.DesignSnakesAndLadder.models.Player> players = List.of(new CaseStudies.DesignSnakesAndLadder.models.Player("Red"),
//                                                                                new CaseStudies.DesignSnakesAndLadder.models.Player( "Blue"),
//                                                                                new CaseStudies.DesignSnakesAndLadder.models.Player("Green"),
//                                                                                new CaseStudies.DesignSnakesAndLadder.models.Player("Yellow"));

        List<CaseStudies.DesignSnakesAndLadder.models.Player> players = List.of(new CaseStudies.DesignSnakesAndLadder.models.Player("Red"),
                                                                                new CaseStudies.DesignSnakesAndLadder.models.Player( "Blue"));

        CaseStudies.DesignSnakesAndLadder.controllers.GameController gameController = new GameController();

        Game game = gameController.createGame(board, players, 1, new Dice(6));

        while (gameController.getGameStatus(game).equals(CaseStudies.DesignSnakesAndLadder.models.GameStatus.IN_PROGRESS)) {
            System.out.println("Please Make the Next Move.");
            gameController.makeMove(game);
        }

        if (gameController.getGameStatus(game).equals(CaseStudies.DesignSnakesAndLadder.models.GameStatus.COMPLETED)) {
            gameController.printNameOfWinners(game);
        }

    }
}
