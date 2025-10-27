package CaseStudies.DesignTicTacToe.exceptions;

public class EmptyMoveException extends Exception {
    public EmptyMoveException() {
        super("Unable to perform undo operation as the game is not started yet.");
    }
}
