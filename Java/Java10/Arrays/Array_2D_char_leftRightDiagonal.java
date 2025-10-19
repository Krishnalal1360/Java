import java.util.Scanner;
public class Array_2D_char_leftRightDiagonal {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both row and column: ");
    int n = sc.nextInt();
    int m = sc.nextInt();
    if(n != m){
      System.out.println("Enter equal size!");
    }else{
      char ar [][] = new char[m][n];
      System.out.println("\nEnter characters: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          ar[i][j] = sc.next().charAt(0);
        }
      }
      System.out.println("\nMatrix: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          System.out.print(ar[i][j]+" ");
        }
        System.out.println();
      }

      System.out.println("\nLeft Diagonal Characters: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          if(i == j){
            System.out.println(ar[i][j]);
            break;
          }
        }
      }

      System.out.println("\nRight Diagonal Characters: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          if((i+j) == (n-1)){
            System.out.println(ar[i][j]);
            break;
          }
        }
      }

    }
    sc.close();
  }
}