import java.util.Scanner;
public class Employee {

  private String p="", n="";
  private double ti=0.0d, t=0.0d;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter PAN Number: ");
    p = sc.next();
    System.out.println("Enter Name: ");
    sc.nextLine();
    n = sc.nextLine();
    System.out.println("Enter Annual Income: ");
    ti = sc.nextDouble();
  }

  private void cal(){
    if(ti <= 100000){
      t = 0.0;
    }else if((ti > 100000) && (ti <= 150000)){
      t = 0.10*ti;
    }else if((ti > 150000) && (ti <= 250000)){
      t = 5000.0+(0.20*ti);
    }else{
      t = 25000.0+(0.30*ti);
    }
  }

  private void display(){
    System.out.println("\nPAN Number: "+p);
    System.out.println("Name: "+n);
    System.out.println("Annual Income: Rs."+ti);
    System.out.println("Tax: Rs."+t);
    System.out.println("Net Income: Rs."+(ti-t));
  }

  public static void main(String[] args) {
    Employee ob1 = new Employee();
    ob1.input();
    ob1.cal();
    ob1.display();
    Employee ob2 = new Employee();
    ob2.input();
    ob2.cal();
    ob2.display();
    Employee ob3 = new Employee();
    ob3.input();
    ob3.cal();
    ob3.display();
    Employee ob4 = new Employee();
    ob4.input();
    ob4.cal();
    ob4.display();
  }
}