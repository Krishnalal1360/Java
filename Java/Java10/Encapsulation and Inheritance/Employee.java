import java.util.Scanner;

class salary{

  private float da=0.0f, hra=0.0f, pf=0.0f, gp=0.0f, np=0.0f;

  public void calculate(float bp){
    da = 0.50f*bp;
    hra = 0.10f*bp;
    gp = bp+da+hra;
    pf = 0.10f*(bp+da);
    np = gp-pf;
  }

  public void display(String n, float bp){
    System.out.println("\nEmployee Name: "+n);
    System.out.println("Basic Pay: Rs."+bp);
    System.out.println("Dearness Allowance: Rs."+da);
    System.out.println("House Rent Allowance: Rs."+hra);
    System.out.println("Gross Pay: Rs."+gp);
    System.out.println("Provided Fund: Rs."+pf);
    System.out.println("Net Pay: Rs."+np);
  }

}

public class Employee extends salary{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Employee Name: ");
    String n = sc.nextLine();
    System.out.println("Enter Basic Salary: ");
    float bp = sc.nextFloat();
    Employee ob1 = new Employee();
    ob1.calculate(bp);
    ob1.display(n, bp);
    sc.close();
  }
}