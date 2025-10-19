import java.util.Scanner;
import java.lang.Math;
public class Menu {
  public static void main(String[] args) {
    double l, b;
    String choice="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter length: ");
    l=sc.nextDouble();
    System.out.println("Enter breadth: ");
    b=sc.nextDouble();
    System.out.println("Length: "+l+" units"+"\nBreadth: "+b+" units");
    System.out.println("Enter area for Area of Rectangle");
    System.out.println("Enter perimeter for Perimeter of Rectangle");
    System.out.println("Enter diagonal for Diagonal of Rectangle");
    System.out.println("Enter your choice: ");
    choice=sc.next();
    switch(choice){
      case "area":
                  double area=l*b;
                  System.out.println("Area of Rectangle: "+area+" sq. units");
                  break;
      case "perimeter":
                  double perimeter=2*(l+b);
                  System.out.println("Perimeter of Rectangle: "+perimeter+" units");
                  break;
      case "diagonal":
                  double diagonal=Math.sqrt(Math.pow(l,2.0)+Math.pow(b,2.0));
                  System.out.println("Diagonal of Rectangle: "+diagonal+" units");
                  break;
      default:
                  System.out.println("Invalid choice");
    }
    sc.close();
  }
}
