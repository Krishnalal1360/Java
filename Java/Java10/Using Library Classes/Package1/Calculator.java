package Package1;
import java.util.Scanner;
public class Calculator {
  public int s;
  public static int s1;
  public static double r;
  public double f=1.0d;
  public void sum(int a, int b){
    s=a+b;
    System.out.println("Sum="+s);
  }
  public void sub(int a, int b){
    s=a-b;
    System.out.println("Sub="+s);
  }
  public static void mul(int a, int b){
    r=a*b;
    System.out.println("Mul="+r);
  }
  public double div(int a, int b){
    try{
      r=(double)(a*f/b*f);
    }catch(Exception e){
      System.out.println("ArithmeticException!");
      System.out.println("Message: "+e.getMessage());
    }
    return r;
  }
  public static int mod(int a, int b){
    try{
      s1=a%b;
    }catch(Exception e){
      System.out.println("ArithmeticException!");
      System.out.println("Message: "+e.getMessage());
    }
    return s1;
  }
  public Calculator(){
    int a, b;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a: ");
    a = sc.nextInt();
    System.out.println("Enter b: ");
    b = sc.nextInt();
    sum(a,b);
    sc.close();
  }
  public static void main(String[] args) {
    Calculator ob = new Calculator();
    ob.sub(10, 20);
    Calculator.mul(10,20);
    System.out.println("Div="+ob.div(10, 20));
    System.out.println("Mod="+mod(10, 20));
  }
}
