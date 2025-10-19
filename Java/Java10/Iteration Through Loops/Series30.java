import java.util.Scanner;
import java.lang.Math;
public class Series30 {
  public static void main(String[] args) {
    int ch=0, n=0;
    double s=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 1 to get sum of n natural numbers");
    System.out.println("Enter 2 to get sum of square of n natural numbers");
    System.out.println("Enter 3 to get sum of cube of n natural numbers");
    System.out.println("Enter your choice: ");
    ch = sc.nextInt();
    switch(ch) {
      case 1:
        System.out.println("Enter the value of n: ");
        n = sc.nextInt();
        s=(n*(n+1))/2;
        System.out.println("Sum="+s);
        break;
      case 2:
        System.out.println("Enter the value of n: ");
        n = sc.nextInt();
        s=(n*(n+1)*(2*n+1))/6;
        System.out.println("Sum="+s);
        break;
      case 3:
        System.out.println("Enter the value of n: ");
        n = sc.nextInt();
        s=(n*(n+1))/2;
        s=Math.pow(s,2);
        System.out.println("Sum="+s);
        break;
      default:
        System.out.println("Invalid choice");
    }
    sc.close();
  }
}