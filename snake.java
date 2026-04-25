import java.util.ArrayList;
import java.util.Scanner;
public class snake {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1 to play ");
        int play = input.nextInt();
        if(play==1){
            clear();
            StartTheGame();
        }else{
            System.out.print("I think you are missing out");
        }
    }
    public static void StartTheGame(){
        int x= 2;
        int y=1;
        int[][] arr = {
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
                {0,1,0,0,0,0},
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
                {0,0,0,0,0,0}};
        //snake at arr[2][1]; arr[x][y];
        boolean gameon = true;
        while(gameon){
            for(int i=0;i<arr.length;i++){
                if(i==0){
                    for(int k=0;k<arr.length*2+3;k++){
                        System.out.print("-");
                    }
                    System.out.println(" ");
                }
                for(int j=0;j<arr[i].length;j++){
                        if(j==0){
                            System.out.print("| ");
                        }
                        System.out.print(arr[i][j]+" ");
                        if(j==arr[i].length-1){
                            System.out.print("|");
                        }
                }
                System.out.println(" ");
                if(i == arr.length-1){
                    for(int k=0;k<arr.length*2+3;k++){
                        System.out.print("-");
                    }
                    System.out.println(" ");
                }
            }
            Scanner input =  new Scanner(System.in);
            String move  = input.nextLine();
            arr[x][y] = 0;
            if("w".equals(move)){
                if(x == 0){
                    System.out.println("GAME OVER");
                    break;
                }
                x -= 1;
            }else if("d".equals(move)){
                if(y == arr[x].length-1){
                    System.out.println("GAME OVER");
                    break;
                }
                y += 1;
            }else if("s".equals(move)){
                if(x == arr.length-1){
                    System.out.println("GAME OVER");
                    break;
                }
                x += 1;
            }else if("a".equals(move)){
                if(y == 0){
                    System.out.println("GAME OVER");
                    break;
                }
                y -= 1;
            }
            arr[x][y] = 1;
            clear();
        }

    }
    public static void clear() {
        for (int i = 0; i < 20; i++) {
            System.out.println();
        }
    }
}