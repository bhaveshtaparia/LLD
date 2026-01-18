public class Main {
    public static void main(String []args){
        Board board = new Board(3);
        Player playerx = new Player(Symbol.X,new HumanPlayerStartegy());
        Player playerO  = new Player(Symbol.O,new HumanPlayerStartegy());
        TicTacToeSystem game = new TicTacToeSystem(board,playerx,playerO);
        game.Start();
    }
}
