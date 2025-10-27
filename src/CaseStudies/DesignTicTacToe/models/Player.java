package CaseStudies.DesignTicTacToe.models;

public abstract class Player {
    private String name;
    private Symbol symbol;
    private PlayerType playerType;

    Player(PlayerType playerType, Symbol symbol) {
        this.playerType = playerType;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    public abstract Move makeMove(Board board);

}
