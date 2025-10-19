import java.util.Scanner;
import java.lang.Math;
public class shape2D_Area1 {

  static private void Area(float r){
    System.out.println("Radius: "+r+" units");
    float a = (float)(Math.PI*Math.pow(r,2));
    System.out.println("Area: "+a+" square units");
  }

  static private void Area(int s){
    System.out.println("Side: "+s+" units");
    float a = (float)(Math.pow(s,2));
    System.out.println("Area: "+a+" square units");
  }

  static private void Area(int l, int b){
    System.out.println("Length: "+l+" units");
    System.out.println("Breadth: "+b+" units");
    float a = (float)(l*b);
    System.out.println("Area: "+a+" square units");
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nCircle");
    System.out.println("Enter radius: ");
    float r = sc.nextFloat();
    Area(r);
    System.out.println("\nSquare");
    int s = sc.nextInt();
    Area(s);
    System.out.println("\nRectangle");
    System.out.println("Enter length: ");
    int l = sc.nextInt();
    System.out.println("Enter breadth: ");
    int b = sc.nextInt();
    Area(l, b);
    sc.close();
  }
}