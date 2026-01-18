public class Board {
    private final int size;
    private final Symbol [][]board;
    private int totalMove=0;
    public Board(int size){
        this.size=size;
        board = new Symbol[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=Symbol.EMPTY;
            }
        }
    }
    public boolean isValid(int r, int c){
        if (r>=0 && c>=0 && r<size && c<size && board[r][c]==Symbol.EMPTY){
            return true;
        }
        return false;
    }

    public Status placeMove(int r, int c, Symbol s){
        board[r][c]=s;
        totalMove++;
        return getLatestStatus(r,c,s);
    }

    public void viewBoard(){
        for(int i=0;i<size;i++){
            for (int j=0;j<size;j++){
                System.out.print(board[i][j]+" | ");
            }
            System.out.println();
        }
    }

    private Status getLatestStatus(int r,int c,Symbol s){
      if(checkRowWin(r,s) || checkColumnWin(c,s) || checkDiagonalWin(r,c,s)){
          if(s==Symbol.O){
              return Status.O_WIN;
          }
          return Status.X_WIN;
      }
      if(totalMove==size*size){
          return Status.DRAW;
      }
      return Status.RUNNING;
    }


    private boolean checkRowWin(int r, Symbol s){
        for(int i=0;i<size;i++){
            if(board[r][i]!=s){
                return false;
            }
        }
        return true;
    }

    private boolean checkColumnWin(int c, Symbol s){
        for(int i=0;i<size;i++){
            if(board[i][c]!=s){
                return false;
            }
        }
        return true;
    }

    private boolean checkDiagonalWin(int r,int c, Symbol s){
        if(r+c==size-1 && checkSecondaryDiagonal(s)){
            return true;
        }
        return r == c && checkPrimaryDiagonal(s);
    }
    private boolean checkPrimaryDiagonal(Symbol s){
        for(int i=0;i<size;i++){
            if(board[i][i]!=s){
                return false;
            }
        }
        return true;
    }

    private boolean checkSecondaryDiagonal(Symbol s){
        int i=0;
        int j=size-1;
        while(i<size){
            if(board[i][j]!=s){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
