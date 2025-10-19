import java.util.Scanner;
import java.lang.Math;
public class shape2D_Perimeter {

  static private void Perimeter(int s){
    System.out.println("Side: "+s+" units");
    float p = 4*s;
    System.out.println("Area of square is "+p+" square units");
  }

  static private void Perimeter(int l, int b){
    System.out.println("Length: "+l+" units");
    System.out.println("Breadth: "+b+" units");
    float p = 2*(l+b);
    System.out.println("Perimeter of rectangle is "+p+" units");
  }

  static private void Perimeter(float r){
    System.out.println("Radius: "+r+" units");
    float p = (float)(2.0*Math.PI*r);
    System.out.println("Perimeter of circle is "+p+" units");
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter A for Square\'s Perimeter");
    System.out.println("Enter B for Rectangle\'s Perimeter");
    System.out.println("Enter C for Circle\'s Perimeter");
    System.out.println("Enter your choice: ");
    char ch = sc.next().charAt(0);
    switch(ch){
      case 'A':
      int s;
      System.out.println("\nSquare");
      System.out.println("Enter side: ");
      s = sc.nextInt();
      Perimeter(s);
      break;

      case 'B':
      int l, b;
      System.out.println("\nRectangle");
      System.out.println("Enter length: ");
      l = sc.nextInt();
      System.out.println("Enter breadth: ");
      b = sc.nextInt();
      Perimeter(l, b);
      break;

      case 'C':
      float r;
      System.out.println("\nCircle");
      System.out.println("Enter radius: ");
      r = sc.nextFloat();
      Perimeter(r);
      break;

      default: 
      System.out.println("\nInvalid Choice!");
    }
    sc.close();
  }
}