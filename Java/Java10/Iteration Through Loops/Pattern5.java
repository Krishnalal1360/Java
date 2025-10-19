import java.util.Scanner;
public class Pattern5 {
  public static void main(String[] args) {
    int n, c=1, c1=2;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        System.out.print(c+" ");
        c=c-2;
      }
      System.out.println();
      c=0;
      c=i+c1;
      c1=c1+1;
    }
    sc.close();
  }
}
