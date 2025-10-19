import java.util.Scanner;
public class Pattern10 {
  public static void main(String[] args) {
    int n, c1=1, c2=1, c3=1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    c2=c1;
    for(int i=n;i>=1;i--){
      for(int j=1;j<=i;j++){
        System.out.print(c1+" ");
        c1=c1+2;
      }
      c3=1;
      for(int k=n-i;k>0;k--){
        System.out.print(c3+" ");
        c3=c3+2;
      }
      System.out.println();
      c2=c2+2;
      c1=c2;
    }
    sc.close();
  }
}