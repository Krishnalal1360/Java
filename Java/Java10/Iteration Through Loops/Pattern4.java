import java.util.Scanner;
public class Pattern4 {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    for(int i=1;i<=n;i=i+1){
      for(int j=1;j<=i;j=j+1){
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