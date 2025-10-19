import java.util.Scanner;
public class Array_2D_right_left_diagonal_sum {
  public static void main(String[] args) {
    int lds=0, rds=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter equal size for both row and column: ");
    int n = sc.nextInt();
    int m = sc.nextInt();
    if(n != m){
      System.out.println("Enter equal size!");
    }else{
      int ar [][] = new int[m][n];
      System.out.println("\nEnter elements: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          ar[i][j] = sc.nextInt();
        }
      }
      System.out.println("\nMatrix: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          System.out.print(ar[i][j]+" ");
        }
        System.out.println();
      }

      for(int i=0;i<n;i++){
        for(int j=0;j<=i;j++){
          if(i == j){
            lds = lds+ar[i][j];
            break;
          }
        }
      }
      System.out.println("\nLeft diagonal elements sum: "+lds);

      for(int i=0;i<=n-1;i++){
        for(int j=m-1;j>=0;j--){
          if((i+j) == (n-1)){
            rds = rds+ar[i][j];
            break;
          }
        }
      }
      System.out.println("\nRight diagonal elements sum: "+rds);
    }
    sc.close();
  }
}