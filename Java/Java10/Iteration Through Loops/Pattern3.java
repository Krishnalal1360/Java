import java.util.Scanner;
public class Pattern3 {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    for(int i=n;i>=1;i--){
      for(int k=1;k<=n-i;k++){
        System.out.print(" ");
      }
      for(int j=i;j>=1;j--){
        System.out.print(j);
      }
      System.out.println();
    }
    sc.close();
  }
}