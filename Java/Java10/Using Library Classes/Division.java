import java.util.Scanner;
public class Division {
  public static void main(String[] args) {
    int a, b;
    double d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number");
    a = sc.nextInt();
    System.out.println("Enter the second number");
    b = sc.nextInt();
    d = (a/b);
    System.out.println("d="+d);
    sc.close();
  }
}