import java.lang.Math;
public class Rectangle {
  public static void main(String[] args) {
    double l=4.0d, b=3.0d;
    double area, perimeter, diagonal;
    area=l*b;
    perimeter=2.0*(l+b);
    diagonal=Math.sqrt(Math.pow(l,2.0)+Math.pow(b,2.0));
    System.out.println("Area of rectangle is "+area+" square units");
    System.out.println("Perimeter of rectangle is "+perimeter+" units");
    System.out.println("Diagonal of rectangle is "+diagonal+" units");
  }
}
