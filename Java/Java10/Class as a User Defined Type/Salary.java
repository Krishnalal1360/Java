import java.util.Scanner;
public class Salary {

  private String nm="", ct="", sp="";
  private long ph=0l;
  private double ms=0.0d;
  private double an=0.0d, tx=0.0d;

  private void getData(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter name: ");
    nm = sc.nextLine();
    System.out.println("Enter city: ");
    ct = sc.next();
    System.out.println("Enter phone number: ");
    ph = sc.nextLong();
    System.out.println("Enter subject specialization: ");
    sp = sc.next();
    System.out.println("Enter monthly salary: ");
    ms = sc.nextDouble();
  }

  private void calTax(){
    an = 12*ms;
    if(an > 175000){
      tx = 0.05*an;
    }
  }

  private void display(){
    System.out.println("\nName: "+nm);
    System.out.println("City: "+ct);
    System.out.println("Subject specialization: "+sp);
    System.out.println("Phone number: +91-"+ph);
    System.out.println("Monthly salary: Rs."+ms);
    System.out.println("Annual salary: Rs."+an);
    System.out.println("Tax: Rs."+tx);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Salary ob1 = new Salary();
    ob1.getData();
    ob1.calTax();
    ob1.display();
    Salary ob2 = new Salary();
    ob2.getData();
    ob2.calTax();
    ob2.display();
    sc.close();
  }
}
