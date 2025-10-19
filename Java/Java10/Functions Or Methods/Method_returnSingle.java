import java.util.Scanner;

public class Method_returnSingle{

  private int add(int a, int b){
    int sum=0;
    sum = a+b;
    return sum;
  }

  private int sub(int a, int b){
    int sub=0;
    sub = a-b;
    return sub;
  }

  private int mul(int a, int b){
    int mul=0;
    mul = a*b;
    return mul;
  }

  private float div(int a, int b){
    float div=0;
    div = (float)(a*1.0/b*1.0);
    return div;
  }
  public static void main(String[] args) {
    int r1=0, r2=0, r3=0;
    float r4=0.0f;
    Scanner sc = new Scanner(System.in);
    Method_returnSingle ob = new Method_returnSingle();
    System.out.println("\nEnter first number: ");
    int a = sc.nextInt();
    System.out.println("\nEnter second number: ");
    int b = sc.nextInt();
    if(a >= b){
      r1 = ob.add(a,b);
      r2 = ob.sub(a,b);
      r3 = ob.mul(a,b);
      r4 = ob.div(a,b);
      System.out.println("\nAddition of two numbers is: "+r1);
      System.out.println("\nSubtraction of two numbers is: "+r2);
      System.out.println("\nMultiplication of two numbers is: "+r3);
      System.out.println("\nDivision of two numbers is: "+r4);
    }else{
      System.out.println("\nEnter first number greater than or equal to second number!");
    }
    sc.close();
  }
}