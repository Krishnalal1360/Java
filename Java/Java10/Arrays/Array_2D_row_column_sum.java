import java.util.Scanner;
public class Array_2D_row_column_sum {
  public static void main(String[] args) {
    int rs=0, cs=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println("\nEnter number of columns: ");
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

    System.out.println("\nRow-wise sum: ");
    for(int i=0;i<ar.length;i++){
      System.out.print("Row "+i+" sum: ");
      rs = 0;
      for(int j=0;j<ar[i].length;j++){
        rs = rs+ar[i][j];
      }
      System.out.print(rs);
      System.out.println();
    }

    System.out.println("\nTranspose Matrix: ");
    for(int i=0;i<ra.length;i++){
      for(int j=0;j<ra[i].length;j++){
        ra[i][j] = ar[j][i];
      }
    }
    for(int i=0;i<ra.length;i++){
      for(int j=0;j<ra[i].length;j++){
        System.out.print(ra[i][j]+" ");
      }
      System.out.println();
    }

    System.out.println("\nColumn-wise sum: ");
    for(int i=0;i<ra.length;i++){
      System.out.print("Column "+i+" sum: ");
      cs = 0;
      for(int j=0;j<ra[i].length;j++){
        cs = cs+ra[i][j];
      }
      System.out.print(cs);
      System.out.println();
    }
    sc.close();
  }
}