import java.util.Scanner;
import java.lang.Math;
public class Interest3 {
  public static void main(String[] args) {
    double p=0.0d, r1=0.0d, r2=0.0d, r3=0.0d, ci=0.0d, a=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter principal: ");
    p=sc.nextDouble();
    System.out.println("Enter rate of interest for first year: ");
    r1=sc.nextDouble();
    System.out.println("Enter rate of interest for second year: ");
    r2=sc.nextDouble();
    System.out.println("Enter rate of interest for third year: ");
    r3=sc.nextDouble();
    a=p*Math.pow((1.0+(r1/100.0)),1.0)*Math.pow((1.0+(r2/100.0)),1.0)*Math.pow((1.0+(r3/100.0)),1.0);
    ci=a-p;
    System.out.println("Maturity Amount: Rs."+a);
    System.out.println("Compound Interest: Rs."+ci);
    sc.close();
  }
}
