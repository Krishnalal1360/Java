import java.util.Scanner;
public class Discount3 {
  public static void main(String[] args) {
    int c=0;
    double p, d1=0.0d, d2=0.0d, dc=0.0d, a=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter flat price: ");
    p=sc.nextDouble();
    System.out.println("Enter 0 for ground floor");
    System.out.println("Enter 1 for first floor");
    System.out.println("Enter 2 for second floor");
    System.out.println("Enter 3 for third floor");
    System.out.println("Enter your choice: ");
    c=sc.nextInt();
    switch(c){
      case 0: 
              d1=0.10d;
              d2=0.08d;
              dc=d1*p;
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              dc=d2*a;
              a=a-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              break;
      case 1:
              d1=0.02d;
              d2=0.01d;
              dc=d1*p;
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              dc=d2*a;
              a=a-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              break;
      case 2:
              d1=0.05d;
              d2=0.05d;
              dc=d1*p;
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              dc=d2*a;
              a=a-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              break;
      case 3:
              d1=0.075d;
              d2=0.10d;
              dc=d1*p;
              a=p-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              dc=d2*a;
              a=a-dc;
              System.out.println("Discount cost: Rs."+dc);
              System.out.println("Amount after discount: "+a);
              break;
      default:
              System.out.println("Invalid choice");
    }
    sc.close();
  }
}
