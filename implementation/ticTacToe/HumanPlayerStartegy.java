import java.util.Scanner;

public class HumanPlayerStartegy implements PlayerStrategy{

    public Status placeMove(Symbol symbol,Board board){
        Scanner sc = new Scanner(System.in);
        int r;
        int c;
        while (true){
            System.out.println("Enter value of row");
            r= sc.nextInt();
            System.out.println("Enter value of Column");
            c=sc.nextInt();
            if(board.isValid(r,c)){
                return board.placeMove(r,c,symbol);
            }else{
                System.out.println("Invalid move , please try again");
            }
        }
    }
}
