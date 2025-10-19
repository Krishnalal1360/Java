import java.util.Scanner;
import java.lang.Math;

public class Quad {

  private float a, b, c, d, r1, r2;

  private Quad(float a, float b, float c){
    this.a = a;
    this.b = b;
    this.c = c;
  }

  private void calculate(){
    d = (b*b)-(4*a*c);
    System.out.println("\nCoefficient a value: "+a);
    System.out.println("Coefficient b value: "+b);
    System.out.println("Coefficient c value: "+c);
    System.out.println("Discriminant value: "+d);
    if(d < 0){
      System.out.println("\nRoots are imaginary so not possible!");
    }else{
      if(d > 0){
        System.out.println("\nRoots are real and unequal!");
        r1 = (float)((-b+Math.sqrt(d))/(2.0*a));
        r2 = (float)((-b-Math.sqrt(d))/(2.0*a));
        System.out.println("Root 1: "+r1);
        System.out.println("Root 2: "+r2);
      }else if(d == 0){
        System.out.println("\nRoots are real and equal!");
        r1 = (float)((-b+Math.sqrt(d))/(2.0*a));
        System.out.println("Roots: "+r1);
      }
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter value for a: ");
    float a = sc.nextFloat();
    System.out.println("Enter value for b: ");
    float b = sc.nextFloat();
    System.out.println("Enter value for c: ");
    float c = sc.nextFloat();
    Quad ob1 = new Quad(a, b, c);
    ob1.calculate();
    sc.close();
  }
}