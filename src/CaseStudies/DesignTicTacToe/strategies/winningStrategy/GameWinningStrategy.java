package CaseStudies.DesignTicTacToe.strategies.winningStrategy;

import CaseStudies.DesignTicTacToe.models.Board;
import CaseStudies.DesignTicTacToe.models.Cell;
import CaseStudies.DesignTicTacToe.models.Player;

public interface GameWinningStrategy {
    Boolean checkIfWon(Board board, Player player, Cell moveCell);
}
