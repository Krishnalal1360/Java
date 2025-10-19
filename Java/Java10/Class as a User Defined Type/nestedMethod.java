import java.util.Scanner;

public class nestedMethod {

  static private int a=0, b=0;

  private void Input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    //sc.close();
  }

  private void Output(int sum){
    System.out.println("Sum of "+a+" and "+b+" is "+sum);
  }

  private void Calculate(){
    Input();
    int sum = a+b;
    Output(sum);
  }

  public static void main(String[] args) {
    nestedMethod ob1 = new nestedMethod();
    ob1.Calculate();
    nestedMethod ob2 = new nestedMethod();
    ob2.Calculate();
  }
}