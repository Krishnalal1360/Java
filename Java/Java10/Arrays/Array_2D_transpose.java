import java.util.Scanner;
public class Array_2D_transpose {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m = sc.nextInt();
    int ar[][] = new int[n][m];
    int ra[][] = new int[m][n];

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

    for(int i=0;i<ra.length;i++){
      for(int j=0;j<ra[i].length;j++){
        ra[i][j] = ar[j][i];
      }
    }
    System.out.println("\nTranspose Matrix: ");
    for(int i=0;i<ra.length;i++){
      for(int j=0;j<ra[i].length;j++){
        System.out.print(ra[i][j]+" ");
      }
      System.out.println();
    }
    sc.close();
  }
}