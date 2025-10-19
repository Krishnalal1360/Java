import java.util.Scanner;

class sal{

  private int bp;
  private float da, hra, gp;

  public void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Basic Pay: ");
    bp = sc.nextInt();
  }

  public void display(){
    da = 0.30f*bp;
    hra = 0.10f*bp;
    gp = bp+da+hra;
    System.out.println("\nBasic Pay: Rs."+bp);
    System.out.println("Dearness Allowance: Rs."+da);
    System.out.println("House Rent Allowance: Rs."+hra);
    System.out.println("Gross Pay: Rs."+gp);
  }

}

public class Salary extends sal {
  public static void main(String[] args) {
    Salary ob1 = new Salary();
    ob1.input();
    ob1.display();
  }
}