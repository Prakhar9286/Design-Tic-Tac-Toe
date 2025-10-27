package CaseStudies.DesignTicTacToe.models;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private List<List<Cell>> board;
    private int dimension;

    public Board(int dimension) {
        this.dimension = dimension;
        board = new ArrayList<>();

        for (int i = 0; i < dimension; ++i) {
            List<Cell> temp = new ArrayList<>();
            for (int j = 0; j < dimension; ++j) {
                Cell cell = new Cell();
                cell.setRow(i);
                cell.setCol(j);
                temp.add(cell);
            }

            board.add(temp);
        }
    }

    public Cell getCell(int i, int j) {
        return board.get(i).get(j);
    }

    public void printBoard() {
        for (List<Cell> row: board) {
            for (Cell cell: row) {
                if (cell.getSymbol() == null) {
                    System.out.print("|   |");
                } else {
                    System.out.printf("| " + cell.getSymbol().getCharacter() + " |");
                }
            }
            System.out.print("\n");
        }
    }

    public List<List<Cell>> getBoard() {
        return board;
    }

    public int getDimension() {
        return dimension;
    }
}
