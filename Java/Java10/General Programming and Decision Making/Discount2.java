import java.util.Scanner;
public class Discount2 {
  public static void main(String[] args) {
    double p=0.0d, dc=0.0d, a=0.0d;
    int choice;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter principal: ");
    p=sc.nextDouble();
    System.out.println("Enter 1 to get single discount");
    System.out.println("Enter 2 to get double discount");
    System.out.println("Enter your choice: ");
    choice=sc.nextInt();
    System.out.println("Principal: Rs."+p);
    switch(choice) {
      case 1:
              double d=0.0d;
              System.out.println("Enter discount: ");
              d=sc.nextDouble();
              dc=(d/100.0)*p;
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              break;
      case 2:
              double d1, d2, td;
              d1=d2=td=0.0d;
              System.out.println("Enter first discount: ");
              d1=sc.nextDouble();
              System.out.println("Enter second discount: ");
              d2=sc.nextDouble();
              td=(d1+d2)-((d1*d2)/100.0);
              dc=(td/100.0)*p;
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              System.out.println("Alternative way: ");
              dc=p*(1.0-(d1/100.0))*(1.0-(d2/100.0));
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              break;
      default:
        System.out.println("Invalid choice");
    }
    sc.close();
  }
}
