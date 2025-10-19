import java.util.Scanner;
import java.lang.Math;
public class Trigo {
  public static void main(String[] args) {
    int deg;
    double rad=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter angle in degrees: ");
    deg=sc.nextInt();
    //rad=(22.0/(7.0*180.0))*deg;
    rad=Math.toRadians(deg);
    System.out.println("Sin("+deg+") = "+Math.sin(rad));
    System.out.println("Cos("+deg+") = "+Math.cos(rad));
    System.out.println("Tan("+deg+") = "+Math.tan(rad));
    sc.close();
  }
}
