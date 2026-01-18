public class Player {
    private final Symbol symbol;
    private final PlayerStrategy playerStrategy;

    public Player(Symbol symbol, PlayerStrategy playerStrategy){
        this.symbol=symbol;
        this.playerStrategy=playerStrategy;
    }

    public Status placeMove(Board board){
        return playerStrategy.placeMove(symbol,board);
    }
}
