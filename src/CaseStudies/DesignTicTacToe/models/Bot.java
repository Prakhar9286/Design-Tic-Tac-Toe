package CaseStudies.DesignTicTacToe.models;

import CaseStudies.DesignTicTacToe.factory.BotPlayingStrategyFactory;
import CaseStudies.DesignTicTacToe.strategies.botPlayingStrategy.BotPlayingStrategy;

public class Bot extends Player {
    private BotPlayingStrategy botPlayingStrategy;
    private BotDifficultyLevel botDifficultyLevel;

    public Bot(Symbol symbol, BotDifficultyLevel botDifficultyLevel) {
        super(PlayerType.BOT, symbol);
        this.botDifficultyLevel = botDifficultyLevel;
        this.botPlayingStrategy = new BotPlayingStrategyFactory().
                createBotPlayingStrategyBasedOnDifficulty(botDifficultyLevel);
    }

    @Override
    public Move makeMove(Board board) {
        return this.botPlayingStrategy.makeNextMove(board, this);
    }
}
