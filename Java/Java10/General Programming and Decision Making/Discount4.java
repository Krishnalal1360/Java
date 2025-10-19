import java.util.Scanner;
public class Discount4 {
  public static void main(String[] args) {
    String n, a;
    double p, d=0.0d, amt=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your name: ");
    n = sc.nextLine();
    System.out.println("Enter your address: ");
    a = sc.nextLine();
    System.out.println("Enter your amount of purchase: ");
    p= sc.nextDouble();
    if(p<=25000){
      char c='\u0000';
      System.out.println("Enter L for Laptop discount: ");
      System.out.println("Enter P for Desktop PC discount: ");
      System.out.println("Enter your choice: ");
      c = sc.next().charAt(0);
      switch(c){
        case 'L':
                  d=0.0*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        case 'P':
                  d=0.05*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        default:
                  System.out.println("Invalid choice");
      }
    }else if(p>25000 && p<=57000){
      char c='\u0000';
      System.out.println("Enter L for Laptop discount: ");
      System.out.println("Enter P for Desktop PC discount: ");
      System.out.println("Enter your choice: ");
      c = sc.next().charAt(0);
      switch(c){
        case 'L':
                  d=0.05*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        case 'P':
                  d=0.075*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        default:
                  System.out.println("Invalid choice");
      }
    }else if(p>57000 && p<=100000){
      char c='\u0000';
      System.out.println("Enter L for Laptop discount: ");
      System.out.println("Enter P for Desktop PC discount: ");
      System.out.println("Enter your choice: ");
      c = sc.next().charAt(0);
      switch(c){
        case 'L':
                  d=0.075*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        case 'P':
                  d=0.10*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        default:
                  System.out.println("Invalid choice");
      }
    }else{
      char c='\u0000';
      System.out.println("Enter L for Laptop discount: ");
      System.out.println("Enter P for Desktop PC discount: ");
      System.out.println("Enter your choice: ");
      c = sc.next().charAt(0);
      switch(c){
        case 'L':
                  d=0.10*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        case 'P':
                  d=0.15*p;
                  amt=p-d;
                  System.out.println("Name: "+n);
                  System.out.println("Address: "+a);
                  System.out.println("Amount of purchase: "+p);
                  System.out.println("Discount: "+d);
                  System.out.println("Net amount: "+amt);
                  break;
        default:
                  System.out.println("Invalid choice");
      }
    }
    sc.close();
  }
}
