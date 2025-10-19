import java.util.Scanner;

public class Method_returnArray{

  private float[] calculator(int a, int b){
    float r=0.0f, ar[];
    ar = new float[4];
    r = a+b;
    ar[0] = r;
    r = a-b;
    ar[1] = r;
    r = a*b;
    ar[2] = r;
    r = (float)(a*1.0/b*1.0);
    ar[3] = r;
    return ar;
  }

  public static void main(String[] args) {
    float ar[];
    Scanner sc = new Scanner(System.in);
    Method_returnArray ob = new Method_returnArray();
    System.out.println("\nEnter first number: ");
    int a = sc.nextInt();
    System.out.println("\nEnter second number: ");
    int b = sc.nextInt();
    if(a >= b){
      //ar = new float[4];
      ar = ob.calculator(a, b);
      System.out.println("\nAddition of two numbers is: "+ar[0]);
      System.out.println("Subtraction of two numbers is: "+ar[1]);
      System.out.println("Multiplication of two numbers is: "+ar[2]);
      System.out.println("Division of two numbers is: "+ar[3]);
    }else{
      System.out.println("\nEnter first number greater than or equal to second number!");
    }
    sc.close();
  }
}