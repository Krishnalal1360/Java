import java.util.Scanner;
import java.lang.Math;
public class Menu1 {
  public static void main(String[] args) {
    String choice="";
    double area=0.0d, a=0.0d, b=0.0d, c=0.0d, s=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter equilateral for Area of Equilateral");
    System.out.println("Enter isosceles for Area of Isosceles");
    System.out.println("Enter scalene for Area of Scalene");
    System.out.println("Enter your choice");
    choice = sc.next();
    switch(choice){
      case "equilateral":
                          System.out.println("Enter side(a): ");
                          a=sc.nextDouble();
                          area=(Math.sqrt(3)/4.0)*(Math.pow(a,2.0));
                          System.out.println("Area of Equilateral Triangle: "+area+" sq. units");
                          break;
      case "isosceles":
                          System.out.println("Enter side/sides(a): ");
                          a=sc.nextDouble();
                          System.out.println("Enter side(b): ");
                          b=sc.nextDouble();
                          area=(1.0/4.0)*b*Math.sqrt((4*Math.pow(a,2.0))-Math.pow(b,2.0));
                          System.out.println("Area od Isosceles Triangle: "+area+" sq. units");
                          break;
      case "scalene":
                          System.out.println("Enter side(a): ");
                          a=sc.nextDouble();
                          System.out.println("Enter side(b): ");
                          b=sc.nextDouble();
                          System.out.println("Enter side(c): ");
                          c=sc.nextDouble();
                          s=(a+b+c)/2.0;
                          area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
                          System.out.println("Area of Scalene Triangle: "+area+" sq. units");
                          break;
      default:
                          System.out.println("Invalid choice");
    }
    sc.close();
  }
}
