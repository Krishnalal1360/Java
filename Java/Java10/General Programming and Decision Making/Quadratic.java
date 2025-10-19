import java.util.Scanner;
import java.lang.Math;
public class Quadratic {
  public static void main(String[] args) {
    int a, b, c;
    double d, r1, r2;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first coefficient a: ");
    a=sc.nextInt();
    System.out.println("Enter second coefficient b: ");
    b=sc.nextInt();
    System.out.println("Enter third coefficient c: ");
    c=sc.nextInt();
    System.out.println("First coefficient: "+a+"\nSecond coefficient: "+b+"\nThird coefficient: "+c);
    d=Math.pow(b,2.0)-(4.0*a*c);
    System.out.println("Discriminant: "+d);
    if(d>0){
      System.out.println("Roots are real and unequal!");
    }else if(d==0){
      System.out.println("Roots are real and equal!");
    }else{
      System.out.println("Roots are imaginary!");
    }
    r1=(-b+Math.sqrt(d))/(2.0*a);
    r2=(-b-Math.sqrt(d))/(2.0*a);
    System.out.println("Roots are "+r1+" and "+r2);
    sc.close();
  }
}
