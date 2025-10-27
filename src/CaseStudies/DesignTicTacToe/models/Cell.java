package CaseStudies.DesignTicTacToe.models;

public class Cell {
    private int row;
    private int col;
    private Symbol symbol;

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public int getCol() {
        return col;
    }

    public boolean isEmpty() {
        return (symbol == null);
    }

}
