import java.util.Scanner;
public class Operator {
  public static void main(String[] args) {
    int a=0, b=0;
    char c='\u0000';
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    System.out.println("Enter * for Multiplication");
    System.out.println("Enter / for Division");
    System.out.println("Enter % for Modulus");
    System.out.println("Enter + for Addition");
    System.out.println("Enter - for Subtraction");
    System.out.println("Enter your choice: ");
    c=sc.next().charAt(0);
    switch(c){
      case '*':
                System.out.println("Multiplication: "+(a*b));
                break;
      case '/':
                System.out.println("Division: "+(a/b));
                break;
      case '%':
                System.out.println("Modulus: "+(a%b));
                break;
      case '+':
                System.out.println("Addition: "+(a+b));
                break;
      case '-':
                System.out.println("Subtraction: "+(a-b));
                break;
      default:
                System.out.println("Invalid choice");
    }
    sc.close();
  }
}
