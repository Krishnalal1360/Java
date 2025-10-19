import java.util.Scanner;
public class Mobike {

  private int d=0;
  private long p=0l;
  private String n="", b="";
  private double r=0.0d;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter customer name: ");
    n = sc.nextLine();
    System.out.println("Enter phone number: ");
    p = sc.nextLong();
    System.out.println("Enter bike number:");
    b = sc.next();
    System.out.println("Enter number of days for the bike to be rent: ");
    d = sc.nextInt();
  }

  private void compute(){
    if(d <= 5){
      r = 500.0*d;
    }else if((d > 5) && (d <= 10)){
      r = (5.0*500.0)+((d-5)*400.0);
    }else{
      r = (5.0*500.0)+(5.0*400.0)+((d-10)*200.0);
    }
  }

  private void display(){
    System.out.println("\nName: "+n);
    System.out.println("Phone number: "+p);
    System.out.println("Bike number: "+b);
    System.out.println("Number of days: "+d+" days");
    System.out.println("Total rent: Rs."+r);
  }

  public static void main(String[] args) {
    Mobike ob1 = new Mobike();
    ob1.input();
    ob1.compute();
    ob1.display();
    Mobike ob2 = new Mobike();
    ob2.input();
    ob2.compute();
    ob2.display();
    Mobike ob3 = new Mobike();
    ob3.input();
    ob3.compute();
    ob3.display();
  }
}