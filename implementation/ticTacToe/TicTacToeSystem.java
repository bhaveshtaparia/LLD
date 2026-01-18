public class TicTacToeSystem {
    private final Board board;
    private final Player playerO;
    private final Player playerX;
    private Player currentPlayer;
    private Status status;

    public TicTacToeSystem (Board board, Player playerX,Player playerO){
        this.board=board;
        this.playerO=playerO;
        this.playerX=playerX;
        this.currentPlayer=playerX;
        this.status=Status.RUNNING;
    }

    public void Start(){
        board.viewBoard();
        while (status==Status.RUNNING){
            makeMove();
            board.viewBoard();
        }
        System.out.println("Result is "+status);
    }

    private void makeMove(){
        if(Status.RUNNING==status){
            if(currentPlayer==playerX){
                System.out.println("Turn of x");
            }else{
                System.out.println("Turn of O");
            }
            status=currentPlayer.placeMove(board);
            switchTurn();
        }
    }

    private void switchTurn(){
        if(currentPlayer==playerO){
            currentPlayer=playerX;
        }else{
            currentPlayer=playerO;
        }
    }
}
