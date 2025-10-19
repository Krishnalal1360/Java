import java.util.Scanner;
public class Square_Symmetric_matrix {
  public static void main(String[] args) {
    int f=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("Enter equal dimensions!");
    }else{
      int ar[][] = new int[n][m];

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

      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          if(i != j){
            if(ar[i][j] != ar[j][i]){
              f = 1;
              break;
            }
          }
        }
      }

      if(f == 1){
        System.out.println("\nMatrix is not Symmetric!");
      }else{
        System.out.println("\nMatrix is Symmetric!");
      }
    }
    sc.close();
  }
}