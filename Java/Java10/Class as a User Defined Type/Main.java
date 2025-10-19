import java.util.Scanner;

class Add{

  static private int a, b;

  public Add(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    //sc.close();
  }

  public void add(){
    int sum = a+b;
    System.out.println("Sum of "+a+" and "+b+" is "+sum);
  }
}

public class Main {
  public static void main(String[] args) {
    Add ob1 = new Add();
    ob1.add();
    Add ob2 = new Add();
    ob2.add();
    Add ob3 = new Add();
    ob3.add();
  }
}