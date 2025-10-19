import java.util.Scanner;
public class Interest {

  private int p=0, t=0;
  private double r=0.0d, si=0.0d, amt=0.0d;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter principal: ");
    p = sc.nextInt();
    System.out.println("Enter time in years: ");
    t = sc.nextInt();
  }

  private void cal(){
    if(t == 1){
      r = 6.5;
    }else if(t == 2){
      r = 7.5;
    }else if(t == 3){
      r = 8.5;
    }else if(t >= 4){
      r = 9.5;
    }
    si = (p*r*t)/100.0;
    amt = p+si;
  }

  private void display(){
    System.out.println("\nPrincipal: Rs."+p);
    System.out.println("Time: "+t+" years");
    System.out.println("Rate: "+r+"%");
    System.out.println("Simple Interest: Rs."+si);
    System.out.println("Amount: Rs."+amt);
  }

  public static void main(String[] args) {
    Interest ob1 = new Interest();
    ob1.input();
    ob1.cal();
    ob1.display();
    Interest ob2 = new Interest();
    ob2.input();
    ob2.cal();
    ob2.display();
    Interest ob3 = new Interest();
    ob3.input();
    ob3.cal();
    ob3.display();
    Interest ob4 = new Interest();
    ob4.input();
    ob4.cal();
    ob4.display();
  }
}