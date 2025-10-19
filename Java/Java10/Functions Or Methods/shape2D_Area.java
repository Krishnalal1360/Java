import java.util.Scanner;
import java.lang.Math;
public class shape2D_Area {

  static private void Area(int a, int b, int c){
    System.out.println("Side a: "+a+" unit");
    System.out.println("Side b: "+b+" unit");
    System.out.println("Side c: "+c+" unit");
    float s = (float)((a+b+c)/2.0);
    System.out.println("Semi-Perimeter: "+s+" unit");
    float area = (float)(Math.sqrt(s*(s-a)*(s-b)*(s-c)));
    System.out.println("Area: "+area+" square units");
  }

  static private void Area(int a, int b, float h){
    System.out.println("First parallel side a: "+a+" unit");
    System.out.println("Second parallel side b: "+b+" unit");
    System.out.println("Height h: "+h+" unit");
    float area = (float)(0.5*(a+b)*h);
    System.out.println("Area: "+area+" square units");
  }

  static private void Area(int d1, int d2){
    System.out.println("First diagonal d1: "+d1+" unit");
    System.out.println("Second diagonal d2: "+d2+" unit");
    float area = (float)(0.5*(d1*d2));
    System.out.println("Area: "+area+" square units");
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nScalene Triangle");
    System.out.println("Enter side a value: ");
    int a = sc.nextInt();
    System.out.println("Enter side b value: ");
    int b = sc.nextInt();
    System.out.println("Enter side c value: ");
    int c = sc.nextInt();
    Area(a, b, c);
    System.out.println("\nTrapezium");
    System.out.println("Enter first parallel side a value: ");
    a = sc.nextInt();
    System.out.println("Enter second parallel side b value: ");
    b = sc.nextInt();
    System.out.println("Enter height h value: ");
    float h = sc.nextInt();
    Area(a, b, h);
    System.out.println("\nRhombus");
    System.out.println("Enter first diagonal d1 value: ");
    int d1 = sc.nextInt();
    System.out.println("Enter second diagonal d2 value: ");
    int d2 = sc.nextInt();
    Area(d1, d2);
    sc.close();
  }
}