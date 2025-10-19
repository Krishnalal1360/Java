import java.util.Scanner;
import java.lang.Math;
public class Volume {
  public static void main(String[] args) {
    String s="";
    double v=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter cube to calculate volume of cube");
    System.out.println("Enter sphere to calculate volume of sphere");
    System.out.println("Enter cuboid to calculate volume of cuboid");
    System.out.println("Enter your choice: ");
    s = sc.next();
    switch(s){
      case "cube":
                    double a;
                    System.out.println("Enter side(a): ");
                    a=sc.nextDouble();
                    v=Math.pow(a,3.0);
                    System.out.println("Volume of Cube: "+v+" cubic units");
                    break;
      case "sphere":
                    double r;
                    System.out.println("Enter radius(r): ");
                    r=sc.nextDouble();
                    v=(4.0/3.0)*Math.PI*Math.pow(r,3.0);
                    System.out.println("Volume of Sphere: "+v+" cubic units");
                    break;
      case "cuboid":
                    double l, b, h;
                    System.out.println("Enter length(l): ");
                    l=sc.nextDouble();
                    System.out.println("Enter breadth(b): ");
                    b=sc.nextDouble();
                    System.out.println("Enter height(h): ");
                    h=sc.nextDouble();
                    v=l*b*h;
                    System.out.println("Volume of Cuboid: "+v+" cubic units");
                    break;
      default:
                    System.out.println("Invalid choice");
    }
    sc.close();
  }
}
