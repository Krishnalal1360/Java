import java.util.Scanner;
public class Pattern9 {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        System.out.print(i+" ");
      }
      for(int k=i+1;k<=n;k++){
        System.out.print(k+" ");
      }
      System.out.println();
    }
    sc.close();
  }
}