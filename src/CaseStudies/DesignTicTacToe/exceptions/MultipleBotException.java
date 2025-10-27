package CaseStudies.DesignTicTacToe.exceptions;

public class MultipleBotException extends Exception {
    public MultipleBotException() {
        super("Multiple Bots are not allowed in the Game");
    }
}
