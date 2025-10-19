import java.util.Scanner;
public class Fibonacci {
  public static void main(String[] args) {
    int a=0, b=1, c=0, n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter how many terms: ");
    n = sc.nextInt();
    System.out.print(a+"\t"+b);
    for(int i=1;i<=n-2;i++){
      c=a+b;
      System.out.print("\t"+c);
      a=b;
      b=c;
    }
    sc.close();
  }
}
