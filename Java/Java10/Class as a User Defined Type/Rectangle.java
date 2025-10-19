import java.util.Scanner;
import java.lang.Math;
class Rect{
  static public int l=0, b=0;
  public Rect(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter length for rectangle: ");
    l = sc.nextInt();
    System.out.println("Enter breadth for rectangle: ");
    b = sc.nextInt();
  }
  public void Data(){
    System.out.println("\nLength: "+l+" units");
    System.out.println("Breadth: "+b+" units");
  }
  public void Calculate(){
    int p = 2*(l+b);
    int a = l*b;
    double d = Math.sqrt(Math.pow(l, 2)+Math.pow(b, 2));
    Display(p, a, d);
  }
  public void Display(int p, int a, double d){
    System.out.println("\nPerimeter: "+p+" units");
    System.out.println("Area: "+a+" square units");
    System.out.println("Diagonal: "+d+" units");
  }
}

public class Rectangle {
  public static void main(String[] args) {
    Rect ob1 = new Rect();
    ob1.Data();
    ob1.Calculate();
    Rect ob2 = new Rect();
    ob2.Data();
    ob2.Calculate();
    Rect ob3 = new Rect();
    ob3.Data();
    ob3.Calculate();
  }
}
