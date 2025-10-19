import java.util.Scanner;
import java.lang.Math;
public class Math_Class1 {
  public static void main(String[] args) {
    String c="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter log for natural logarithm");
    System.out.println("Enter absolute for absolute number");
    System.out.println("Enter root for square root");
    System.out.println("Enter random for random numbers between inclusive of 0 to 100");
    System.out.println("Enter your choice: ");
    c=sc.next();
    switch(c){
      case "log":
        double a=0.0d;
        System.out.println("Enter number: ");
        a=sc.nextDouble();
        System.out.println("Natural logarithm of "+a+" is "+Math.log(a));
        break;
      case "absolute":
        System.out.println("Enter number: ");
        a=sc.nextDouble();
        System.out.println("Absolute number of "+a+" is "+Math.abs(a));
        break;
      case "root":
        System.out.println("Enter number: ");
        a=sc.nextDouble();
        System.out.println("Square root of "+a+" is "+Math.sqrt(a));
        break;
      case "random":
        System.out.println("Random number between inclusive of 0 to 100 is "+((int)(Math.random()*101)));
        break;
      default:
        System.out.println("Invalid choice");
    }
    //System.out.println((int)(Math.random()*101));
    sc.close();
  }
}
