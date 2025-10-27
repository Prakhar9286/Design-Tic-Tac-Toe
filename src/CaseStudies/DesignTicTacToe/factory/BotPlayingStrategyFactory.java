package CaseStudies.DesignTicTacToe.factory;

import CaseStudies.DesignTicTacToe.models.BotDifficultyLevel;
import CaseStudies.DesignTicTacToe.strategies.botPlayingStrategy.BotPlayingStrategy;
import CaseStudies.DesignTicTacToe.strategies.botPlayingStrategy.RandomBotPlayingStrategy;

import java.lang.runtime.SwitchBootstraps;

public class BotPlayingStrategyFactory {

    public BotPlayingStrategy createBotPlayingStrategyBasedOnDifficulty(BotDifficultyLevel botDifficultyLevel) {
        return switch (botDifficultyLevel) {
            case EASY, MEDIUM, HARD -> new RandomBotPlayingStrategy();
        };
    }

}
