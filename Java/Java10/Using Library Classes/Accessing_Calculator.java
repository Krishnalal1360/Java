import java.util.Scanner;
import Package1.Calculator;
public class Accessing_Calculator {
  public static void main(String[] args) {
    int a, b;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a: ");
    a = sc.nextInt();
    System.out.println("Enter b: ");
    b = sc.nextInt();
    Calculator ob = new Calculator();
    ob.sum(a,b);
    /*ob.sub(10, 20);
    Calculator.mul(10,20);
    System.out.println("Div="+ob.div(10, 20));
    System.out.println("Mod="+Calculator.mod(10, 20));*/
    sc.close();
  }
}