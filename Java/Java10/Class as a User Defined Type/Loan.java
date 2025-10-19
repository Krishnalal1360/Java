import java.util.Scanner;
public class Loan {

  private int t=0;
  private double p=0.0d, r=0.0d, s=0.0d, a=0.0d;

  private void getdata(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Principal: ");
    p = sc.nextDouble();
    System.out.println("Enter time in years: ");
    t = sc.nextInt();
  }

  private void calculate(){
    if(t <= 5){
      r = 15.0;
    }else if((t > 5) && (t <= 10)){
      r = 12.0;
    }else{
      r = 10.0;
    }
    s = (p*r*t)/100.0;
    a = p+s;
  }

  private void display(){
    System.out.println("\nPrincipal: "+p);
    System.out.println("Time: "+t+" years");
    System.out.println("Rate: "+r+"%");
    System.out.println("Simple Interest: Rs."+s);
    System.out.println("Amount: Rs."+a);
  }

  public static void main(String[] args) {
    Loan ob1 = new Loan();
    ob1.getdata();
    ob1.calculate();
    ob1.display();
    Loan ob2 = new Loan();
    ob2.getdata();
    ob2.calculate();
    ob2.display();
    Loan ob3 = new Loan();
    ob3.getdata();
    ob3.calculate();
    ob3.display();
  }
}