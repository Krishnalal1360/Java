import java.util.Scanner;
import java.lang.Math;
public class Area {
  public static void main(String[] args) {
    char c='\u0000';
    double area=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter c to calculate area of circle: ");
    System.out.println("Enter s to calculate area of square: ");
    System.out.println("Enter r to calculate area of rectangle: ");
    System.out.println("Enter your choice: ");
    c = sc.next().charAt(0);
    switch(c){
      case 'c':
                System.out.println("Enter radius: ");
                double r=sc.nextDouble();
                area=Math.PI*Math.pow(r,2.0);
                System.out.println("Area of circle is: "+area+" square units");
                break;
      case 's':
                System.out.println("Enter side: ");
                double s=sc.nextDouble();
                area=Math.pow(s, 2.0);
                System.out.println("Area of square is: "+area+" square units");
                break;
      case 'r':
                System.out.println("Enter length: ");
                double l=sc.nextDouble();
                System.out.println("Enter breadth: ");
                double b=sc.nextDouble();
                area=l*b;
                System.out.println("Area of rectangle is: "+area+" square units");
                break;
      default:
                System.out.println("Invalid choice");
    }
    sc.close();
  }
}
