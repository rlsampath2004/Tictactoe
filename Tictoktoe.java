import java.util.*;
public class Tictoktoe {
    static char arr[][];
    public static void main(String[] args){
         arr=new char[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=' ';
            }
            
        }
        Scanner sc=new Scanner(System.in);
        char player='X';
        char otherplayer='Y';
        int count=0;

        while(true){
            
            System.out.println("Current player: "+player);
            System.out.println("Enter row and column (0-2) for your move:");
            displayBoard();
            int row=sc.nextInt();
            int col=sc.nextInt();
            if(row<0 || row>2 || col<0 || col>2){
                System.out.println("Invalid input");
                continue;
            }
            if(arr[row][col]!=' '){
                System.out.println("Cell already occupied");
                continue;
            }
            arr[row][col]=player;
            displayBoard();
            if(checkWin(arr,player)){
                System.out.println("Player  wins!"+ player);
                break;
            }
            if(count>8){
            if(draw(arr)){
                System.out.println("It's a draw!");
                break;
            }
        }
            char temp=player;
            player=otherplayer;
            otherplayer=temp;
            count++;


        }
       
    }
    
    public static boolean checkWin(char arr[][], char player){
        for(int i=0;i<3;i++){
            if(arr[i][0]==player && arr[i][1]==player && arr[i][2]==player){
                return true;
            }
            if(arr[0][i]==player && arr[1][i]==player && arr[2][i]==player){
                return true;
            }
        }
        if(arr[0][0]==player && arr[1][1]==player && arr[2][2]==player){
            return true;
        }
        if(arr[0][2]==player && arr[1][1]==player && arr[2][0]==player){
            return true;
        }
        return false;
    }
    public static boolean draw(char arr[][]){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(arr[i][j]==' '){
                    return false;
                }
            }
        }
        return true;
    }
    
    public static void displayBoard(){
        System.out.println("Current board:");
        System.out.println("-------------");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(arr[i][j]+" |");
            }
            System.out.println("--------------");
        }

    }
}
