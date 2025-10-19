import java.util.Scanner;
public class Two_array_diff {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("\nArray 1: ");
    System.out.println("Enter number of rows: ");
    int n1 = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m1 = sc.nextInt();

    System.out.println("\nArray 2: ");
    System.out.println("Enter number of rows: ");
    int n2 = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m2 = sc.nextInt();

    if((n1 != n2) && (m1 != m2)){
      System.out.println("Enter equal dimensions for both array!");
    }else{
      int ar1[][] = new int[n1][m1];
      int ar2[][] = new int[n2][m2];
      int ar3[][] = new int[n1][m2];

      System.out.println("\nEnter elements for Array 1: ");
      for(int i=0;i<ar1.length;i++){
        for(int j=0;j<ar1[i].length;j++){
          ar1[i][j] = sc.nextInt();
        }
      }
      System.out.println("\nMatrix 1: ");
      for(int i=0;i<ar1.length;i++){
        for(int j=0;j<ar1[i].length;j++){
          System.out.print(ar1[i][j]+" ");
        }
        System.out.println();
      }

      System.out.println("\nEnter elements for Array 2: ");
      for(int i=0;i<ar2.length;i++){
        for(int j=0;j<ar2[i].length;j++){
          ar2[i][j] = sc.nextInt();
        }
      }
      System.out.println("\nMatrix 2: ");
      for(int i=0;i<ar2.length;i++){
        for(int j=0;j<ar2[i].length;j++){
          System.out.print(ar2[i][j]+" ");
        }
        System.out.println();
      }   
      
      System.out.println("\nMatrix 3: ");
      for(int i=0;i<ar3.length;i++){
        for(int j=0;j<ar3[i].length;j++){
          ar3[i][j] = ar1[i][j]-ar2[i][j];
        }
      }
      for(int i=0;i<ar3.length;i++){
        for(int j=0;j<ar3[i].length;j++){
          System.out.print(ar3[i][j]+" ");
        }
        System.out.println();
      }
    }
    sc.close();
  }
}