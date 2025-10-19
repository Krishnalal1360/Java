import java.util.Scanner;
import java.lang.String;
import java.lang.Integer;
public class Array_2D_cricketer_runs {
  public static void main(String[] args) {
    int max=0, score=0, pi=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of players: ");
    int n = sc.nextInt();

    if(n>=1 && n<=11){
      String ar[][] = new String[n][2];
      
      System.out.println("\nEnter Player name followed by Score: ");
      sc.nextLine();
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          ar[i][j] = sc.nextLine();
        }
      }

      System.out.println("\nPlayer Names and Scores: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          System.out.println(ar[i][j]);
        }
      }

      max = Integer.parseInt(ar[0][1]);
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          if(j == 1){
            score = Integer.parseInt(ar[i][j]);
            if(score > max){
              max = score;
              pi = i;
            }
          }
        }
      }

      System.out.println("\nPlayer "+ar[pi][0]+" has scored "+ar[pi][1]+" as highest runs!!");
    }else{
      System.out.println("\nEnter atleast 1 but atmost 11!");
    }
    sc.close();
  }
}