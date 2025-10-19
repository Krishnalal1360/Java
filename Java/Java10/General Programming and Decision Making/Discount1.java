import java.util.Scanner;
public class Discount1 {
  public static void main(String[] args) {
    double tc=0.0d, d=0.0d, dc=0.0d, amt=0.0d, st=0.0d, stc=0.0d, tamt=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter total cost: ");
    tc=sc.nextDouble();
    System.out.println("Enter discount: ");
    d=sc.nextDouble();
    dc=(d/100.0)*tc;
    amt=tc-dc;
    System.out.println("Enter rate of sales tax: ");
    st=sc.nextDouble();
    stc=(st/100.0)*amt;
    tamt=amt+stc;
    System.out.println("Total cost: Rs."+tc);
    System.out.println("Discount cost: Rs."+dc);
    System.out.println("Amount after discount: Rs."+amt);
    System.out.println("Sales Tax: Rs."+stc);
    System.out.println("Amount after sales tax: Rs."+tamt);
    sc.close();
  }
}
