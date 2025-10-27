package CaseStudies.DesignTicTacToe.strategies.botPlayingStrategy;

import CaseStudies.DesignTicTacToe.models.Board;
import CaseStudies.DesignTicTacToe.models.Move;
import CaseStudies.DesignTicTacToe.models.Player;
import CaseStudies.DesignTicTacToe.models.Symbol;

public interface BotPlayingStrategy {
    Move makeNextMove(Board board, Player player);
}
