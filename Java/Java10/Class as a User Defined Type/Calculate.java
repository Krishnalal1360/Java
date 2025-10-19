import java.util.Scanner;
public class Calculate {

  private int n1=0, n2=0, s=0, d=0;

  private void inputData(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter first number: ");
    n1 = sc.nextInt();
    System.out.println("Enter second number: ");
    n2 = sc.nextInt();  
  }

  private void calculate(){
    s = n1+n2;
    d = n1-n2;
  }

  private void outputData(){
    System.out.println("\nFirst number="+n1);
    System.out.println("Second number="+n2);
    System.out.println("Sum="+s);
    System.out.println("Difference="+d);
  }

  public static void main(String[] args) {
    Calculate ob1 = new Calculate();
    ob1.inputData();
    ob1.calculate();
    ob1.outputData();
  }
}