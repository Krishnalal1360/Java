import java.util.Scanner;

public class Employee {

  static private String n="", en="";
  static double bp=0.0d, hra=0.0d, da=0.0d, pf=0.0d, gp=0.0d, np=0.0d;

  private Employee(String n, String en, double bp){
    Employee.n = n;
    Employee.en = en;
    Employee.bp = bp;
  }

  private void compute(){
    da = 0.30*bp;
    hra = 0.15*bp;
    pf = 0.12*bp;
    gp = bp+hra+da;
    np = gp-pf;
  }

  private void display(){
    System.out.println("\nEmployee Name: "+n);
    System.out.println("Employee Number: "+en);
    System.out.println("Basic Pay: Rs."+bp);
    System.out.println("House Rent Allowance: Rs."+hra);
    System.out.println("Dearness Allowance: Rs."+da);
    System.out.println("Provided Fund: Rs."+pf);
    System.out.println("Gross Pay: Rs."+gp);
    System.out.println("Net Pay: Rs."+np);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Name: ");
    n = sc.nextLine();
    System.out.println("Enter Employee Number: ");
    en = sc.next();
    System.out.println("Enter Basic Pay: ");
    bp = sc.nextDouble();
    Employee ob1 = new Employee(n, en, bp);
    ob1.compute();
    ob1.display();
    sc.close();
  }
}