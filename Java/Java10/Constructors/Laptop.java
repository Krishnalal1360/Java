import java.util.Scanner;

public class Laptop {

  private String n="";
  private int p=0;
  private double dc=0.0d, amt=0.0d, d=0.0d;

  private Laptop(String n, int p){
    this.n = n;
    this.p = p;
  }

  private void compute(){
    if(p <= 25000){
      d = 5.0;
    }else if((p > 25000) && (p <= 50000)){
      d = 7.5;
    }else if((p > 50000) && (p <= 100000)){
      d = 10.0;
    }else{
      d = 15.0;
    }
    dc = (d*p)/100.0;
    amt = p-dc;
    System.out.println("\nName: "+n);
    System.out.println("Laptop Price: Rs."+p);
    System.out.println("Discount Percentage: "+d+"%");
    System.out.println("Discount Amount: Rs."+dc);
    System.out.println("Amount to be paid: Rs."+amt);
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter Name: ");
    String n = sc.nextLine();
    System.out.println("Enter Laptop Price: ");
    int p = sc.nextInt();
    Laptop ob1 = new Laptop(n, p);
    ob1.compute();

    System.out.println("\nEnter Name: ");
    sc.nextLine();
    n = sc.nextLine();
    System.out.println("Enter Laptop Price: ");
    p = sc.nextInt();
    Laptop ob2 = new Laptop(n, p);
    ob2.compute();

    System.out.println("\nEnter Name: ");
    sc.nextLine();
    n = sc.nextLine();
    System.out.println("Enter Laptop Price: ");
    p = sc.nextInt();
    Laptop ob3 = new Laptop(n, p);
    ob3.compute();

    System.out.println("\nEnter Name: ");
    sc.nextLine();
    n = sc.nextLine();
    System.out.println("Enter Laptop Price: ");
    p = sc.nextInt();
    Laptop ob4 = new Laptop(n, p);
    ob4.compute();

    sc.close();
  }
}