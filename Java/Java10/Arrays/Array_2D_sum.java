import java.util.Scanner;
public class Array_2D_sum {
  public static void main(String[] args) {
    int sum=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println("\nEnter number of columns: ");
    int m = sc.nextInt();
    int ar[][] = new int[n][m];

    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        ar[i][j] = sc.nextInt();
      }
    }
    System.out.println("\nElements are: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        System.out.println("ar["+i+"]["+j+"]="+ar[i][j]);
      }
    }

    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        sum = sum+ar[i][j];
      }
    }
    System.out.println("\nSum="+sum);
    sc.close();
  }
}