package CaseStudies.DesignTicTacToe.strategies.winningStrategy;

import CaseStudies.DesignTicTacToe.models.Board;
import CaseStudies.DesignTicTacToe.models.Cell;
import CaseStudies.DesignTicTacToe.models.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BigO_1_WinningStrategy implements GameWinningStrategy {
    private List<HashMap<Character, Integer>> rowCharCount;
    private List<HashMap<Character, Integer>> colCharCount;
    private HashMap<Character, Integer> diagonal;
    private HashMap<Character, Integer> antiDiagonal;

    public void initializeBoard(Board board) {
        rowCharCount = new ArrayList<>();
        colCharCount = new ArrayList<>();
        diagonal = new HashMap<>();
        antiDiagonal = new HashMap<>();

        for(int i = 0; i< board.getDimension(); i++) {
            rowCharCount.add(new HashMap<>());
            colCharCount.add(new HashMap<>());
        }
    }

    @Override
    public Boolean checkIfWon(Board board, Player player, Cell moveCell) {
        if(rowCharCount == null) {
            initializeBoard(board);
        }

        int row = moveCell.getRow();
        int col = moveCell.getCol();

        rowCharCount.get(row).put(moveCell.getSymbol().getCharacter(),
                rowCharCount.get(row).getOrDefault(moveCell.getSymbol().getCharacter(), 0)+1);

        colCharCount.get(col).put(moveCell.getSymbol().getCharacter(),
                colCharCount.get(col).getOrDefault(moveCell.getSymbol().getCharacter(), 0)+1);

        if(col == row) {
            diagonal.put(moveCell.getSymbol().getCharacter(),
                    diagonal.getOrDefault(moveCell.getSymbol().getCharacter(), 0) + 1);

            if(diagonal.get(moveCell.getSymbol().getCharacter()).equals(board.getDimension())) return true;
        }

        if(row == board.getDimension() - col - 1) {
            antiDiagonal.put(moveCell.getSymbol().getCharacter(),
                    antiDiagonal.getOrDefault(moveCell.getSymbol().getCharacter(), 0) + 1);
            if(antiDiagonal.get(moveCell.getSymbol().getCharacter()).equals(board.getDimension())) return true;
        }

        if(rowCharCount.get(row).get(moveCell.getSymbol().getCharacter()).equals(board.getDimension())) {
            return true;
        }

        if(colCharCount.get(col).get(moveCell.getSymbol().getCharacter()).equals(board.getDimension())) {
            return true;
        }

        return false;
    }
}
