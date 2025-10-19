import java.util.Scanner;
public class Pattern1 {
  public static void main(String[] args) {
    int n, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        c=c+1;
        System.out.print(c+"\t");
      }
      System.out.println();
    }
    sc.close();
  }
}
