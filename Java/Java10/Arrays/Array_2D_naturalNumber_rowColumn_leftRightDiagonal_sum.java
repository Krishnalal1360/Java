import java.util.Scanner;
public class Array_2D_naturalNumber_rowColumn_leftRightDiagonal_sum {
  public static void main(String[] args) {
    int num=0, f=0, sum=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal number of rows and columns: ");
    System.out.println("Enter number of rows: ");
    int n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m = sc.nextInt();
    int ar[][] = new int[n][m];
    int ar1[][] = new int[m][n];

    if(n != m){
      System.out.println("\nEnter equal size for Square Matrix!");
    }else{
      System.out.println("\nEnter numbers: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          num = sc.nextInt();
          if(num > 0){
            ar[i][j] = num;
          }else{
            f = 1;
            break;
          }
        }
        if(f == 1){
          break;
        }
      }
      if(f == 1){
        System.out.println("\nEnter Natural Number!");
      }else{
        System.out.println("\nMatrix: ");
        for(int i=0;i<ar.length;i++){
          for(int j=0;j<ar[i].length;j++){
            System.out.print(ar[i][j]+" ");
          }
          System.out.println();
        }
  
        System.out.println("\nRow-wise Sum");
        for(int i=0;i<ar.length;i++){
          System.out.println("Row "+i);
          System.out.print("Sum: ");
          for(int j=0;j<ar[i].length;j++){
            sum = sum+ar[i][j];
          }
          System.out.print(sum);
          sum = 0;
          System.out.println();
        }
  
        System.out.println("\nTranspose Matrix: ");
        for(int i=0;i<ar1.length;i++){
          for(int j=0;j<ar1[i].length;j++){
            ar1[i][j] = ar[j][i];
          }
        }
        for(int i=0;i<ar1.length;i++){
          for(int j=0;j<ar1[i].length;j++){
            System.out.print(ar1[i][j]+" ");
          }
          System.out.println();
        }
  
        System.out.println("\nColumn-wise Sum");
        for(int i=0;i<ar1.length;i++){
          System.out.println("Column "+i);
          System.out.print("Sum: ");
          for(int j=0;j<ar1[i].length;j++){
            sum = sum+ar1[i][j];
          }
          System.out.print(sum);
          System.out.println();
          sum = 0;
        }

        System.out.println("\nLeft Diagonal Sum");
        for(int i=0;i<ar.length;i++){
          for(int j=0;j<ar[i].length;j++){
            if(i == j){
              sum = sum+ar[i][j];
              break;
            }
          }
        }
        System.out.println("Sum: "+sum);

        sum=0;
        System.out.println("\nRight Diagonal Sum");
        for(int i=0;i<ar.length;i++){
          for(int j=0;j<ar[i].length;j++){
            if((i+j) == (n-1)){
              sum = sum+ar[i][j];
              break;
            }
          }
        }
        System.out.println("Sum: "+sum);
      }
    }
    sc.close();
  }
}