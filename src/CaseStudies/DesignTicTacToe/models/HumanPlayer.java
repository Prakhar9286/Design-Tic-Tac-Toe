package CaseStudies.DesignTicTacToe.models;

import java.util.Scanner;

public class HumanPlayer extends Player {

    public HumanPlayer(Symbol symbol) {
        super(PlayerType.HUMAN, symbol);
    }

    @Override
    public Move makeMove(Board board) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Please provide the row number : ");
        int row = scanner.nextInt();

        System.out.println(" Please provide the column number: ");
        int col = scanner.nextInt();

        while(board.getCell(row, col).getSymbol() != null) {
            System.out.println("Invalid Move!! Re-enter row");
            row = scanner.nextInt();

            System.out.println("Invalid Move!! Re-enter col");
            col = scanner.nextInt();
        }

        Move move = new Move();
        move.setCell(board.getCell(row, col));
        move.setPlayer(this);
        move.setSymbol(this.getSymbol());

        return move;
    }
}
