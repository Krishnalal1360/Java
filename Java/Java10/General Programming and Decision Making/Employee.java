import java.util.Scanner;
public class Employee {
  public static void main(String[] args) {
    double bp, np, gp;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter basic pay: ");
    bp=sc.nextDouble();
    double da=0.25*bp;
    double hra=0.15*bp;
    double pf=0.0833*bp;
    np=bp+da+hra;
    gp=np-pf;
    System.out.println("Basic pay: Rs."+bp);
    System.out.println("Dearness Allowance: Rs."+da);
    System.out.println("House Rent Allowance: Rs."+hra);
    System.out.println("Provident Fund: Rs."+pf);
    System.out.println("Net pay: Rs."+np);
    System.out.println("Gross pay: Rs."+gp);
    sc.close();
  }
}
