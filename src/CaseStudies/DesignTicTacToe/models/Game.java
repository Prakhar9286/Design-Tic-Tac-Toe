package CaseStudies.DesignTicTacToe.models;

import CaseStudies.DesignTicTacToe.exceptions.EmptyMoveException;
import CaseStudies.DesignTicTacToe.exceptions.MultipleBotException;
import CaseStudies.DesignTicTacToe.strategies.winningStrategy.GameWinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> moves;
    private List<GameWinningStrategy> gameWinningStrategies;
    private int lastPlayerIndex;
    private GameStatus gameStatus;
    private Player winner;

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    private Game() {
        this.players = new ArrayList<>();
        this.moves = new ArrayList<>();
        this.gameWinningStrategies = new ArrayList<>();
        this.lastPlayerIndex = -1;
        this.gameStatus = GameStatus.IN_PROGRESS;
    }

    public Player getWinner() {
        return winner;
    }

    public Board getBoard() {
        return board;
    }

    public void makeMove() {
        lastPlayerIndex += 1;
        lastPlayerIndex = (lastPlayerIndex)%this.players.size();

        Move move = this.players.get(this.lastPlayerIndex).makeMove(this.board);
        this.moves.add(move);
        move.getCell().setSymbol(move.getSymbol());

        for(GameWinningStrategy gameWinningStrategy : gameWinningStrategies) {
            if(gameWinningStrategy.checkIfWon(board, this.players.get(lastPlayerIndex), move.getCell())) {
                gameStatus = GameStatus.WON;
                winner = this.players.get(lastPlayerIndex);
                return;
            }
        }

        if(moves.size() == board.getDimension() * board.getDimension()) {
            gameStatus = GameStatus.DRAW;
        }
    }

    public void undo() throws EmptyMoveException {
        if(this.moves.size() == 0) {
            throw new EmptyMoveException();
        }

        Move lastMove = moves.get(moves.size()-1);
        Cell relevantCell = moves.getLast().getCell();
        relevantCell.setSymbol(null);
        lastPlayerIndex -= 1;
        lastPlayerIndex = (lastPlayerIndex + this.players.size())%this.players.size();
        this.moves.remove(lastMove);
    }

    public static Builder create() {
        return new Builder();
    }

    public static class Builder {
        private List<Player> players;
        private List<GameWinningStrategy> gameWinningStrategies;
        private int dimension;

        Builder() {
            this.players = new ArrayList<>();
            this.gameWinningStrategies = new ArrayList<>();
        }

        public Builder addGameWinningStrategy(GameWinningStrategy strategy) {
            this.gameWinningStrategies.add(strategy);
            return this;
        }

        public Builder addGameWinningStrategies(List<GameWinningStrategy> strategies) {
            this.gameWinningStrategies.addAll(strategies);
            return this;
        }

        public Builder addPlayer(Player player) {
            this.players.add(player);
            return this;
        }

        public Builder addPlayers(List<Player> players) {
            this.players.addAll(players);
            return this;
        }

        public Builder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public Boolean checkIfMultipleBots() {
            int numberOfBots = 0;
            for(Player player : players) {
                if(player.getPlayerType().equals(PlayerType.BOT)) {
                    numberOfBots++;
                    if(numberOfBots > 1) break;
                }
            }

            return (numberOfBots > 1);
        }

        public Game build() throws MultipleBotException {
            if(checkIfMultipleBots()) {
                throw new MultipleBotException();
            }

            Game game = new Game();
            game.players.addAll(this.players);
            game.gameWinningStrategies.addAll(this.gameWinningStrategies);
            game.board = new Board(dimension);

            return game;
        }
    }
}
