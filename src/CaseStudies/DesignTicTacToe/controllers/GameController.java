package CaseStudies.DesignTicTacToe.controllers;

import CaseStudies.DesignTicTacToe.exceptions.EmptyMoveException;
import CaseStudies.DesignTicTacToe.models.Game;
import CaseStudies.DesignTicTacToe.models.GameStatus;
import CaseStudies.DesignTicTacToe.models.Player;
import CaseStudies.DesignTicTacToe.strategies.winningStrategy.GameWinningStrategy;

import java.util.List;

public class GameController {
    public Game createGame(int dimensionOfBoard, List<Player> playerList, List<GameWinningStrategy> gameWinningStrategies) {
        Game game = null;
        try {
            game = Game.create()
                    .setDimension(dimensionOfBoard)
                    .addGameWinningStrategies(gameWinningStrategies)
                    .addPlayers(playerList)
                    .build();

        } catch(Exception ex) {
            System.out.println("We did something wrong");
            ex.printStackTrace();
        }

        return game;
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public void undo(Game game) throws EmptyMoveException {
        game.undo();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }

    public GameStatus getGameStatus(Game game) {
        return game.getGameStatus();
    }

    public void display(Game game) {
        game.getBoard().printBoard();
    }
}
