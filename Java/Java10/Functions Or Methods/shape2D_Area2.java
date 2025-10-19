import java.util.Scanner;
public class shape2D_Area2 {

  static private void Area(int b, int h){
    System.out.println("Base: "+b+" units");
    System.out.println("Height: "+h+" units");
    float a = (float)(b*h);
    System.out.println("Area of Parallelogram: "+a+" square units");
  }

  static private void Area(float d1, float d2){
    System.out.println("First Diagonal: "+d1);
    System.out.println("Second Diagonal: "+d2);
    float a = (float)((d1*d2)/2.0);
    System.out.println("Area of Rhombus: "+a+" square units");
  }

  static private void Area(int a, int b, int h){
    System.out.println("First Parallel Side: "+a+" units");
    System.out.println("Second Parallel Side: "+b+" units");
    System.out.println("Height: "+h+" units");
    float a1 = (float)(((a+b)*h)/2.0);
    System.out.println("Area of Trapezium: "+a1+" square units");
  }

  public static void main(String[] args) {
    int a=0, b=0, h=0;
    float d1=0.0f, d2=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter A for Parallelogram\'s Area");
    System.out.println("Enter B for Rhombus\'s Area");
    System.out.println("Enter C for Trapezium\'s Area");
    System.out.println("Enter your choice: ");
    char c = sc.next().charAt(0);
    switch(c){
      case 'A':
      System.out.println("\nParallelogram");
      System.out.println("Enter base: ");
      b = sc.nextInt();
      System.out.println("Enter height: ");
      h = sc.nextInt();
      Area(b, h);
      break;

      case 'B':
      System.out.println("\nRhombus");
      System.out.println("Enter first diagonal: ");
      d1 = sc.nextFloat();
      System.out.println("Enter second diagonal: ");
      d2 = sc.nextFloat();
      Area(d1, d2);
      break;

      case 'C':
      System.out.println("\nTrapezium");
      System.out.println("Enter first parallel side: ");
      a = sc.nextInt();
      System.out.println("Enter second parallel side: ");
      b = sc.nextInt();
      System.out.println("Enter height: ");
      h = sc.nextInt();
      Area(a, b, h);
      break;

      default:
      System.out.println("Invalid choice!");
    }
    sc.close();
  }
}