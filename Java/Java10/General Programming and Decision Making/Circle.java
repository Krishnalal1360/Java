import java.lang.Math;
public class Circle {
  public static void main(String[] args) {
    double r1=14.0d, r2=7.0d;
    double area1, area2, perimeter1, perimeter2;
    area1=(Math.PI)*(Math.pow(r1,2.0));
    area2=(Math.PI)*(Math.pow(r2, 2.0));
    perimeter1=2.0*(Math.PI)*r1;
    perimeter2=2.0*(Math.PI)*r2;
    System.out.println("Area of circle 1 is "+area1+" square units");
    System.out.println("Area of circle 2 is "+area2+" square units");
    System.out.println("Perimeter of circle 1 is "+perimeter1+" units");
    System.out.println("Perimeter of circle 2 is "+perimeter2+" units");
    System.out.println("Area of hollow ring is "+(area1-area2)+" square units");
  }
}
