import java.util.Scanner;
public class discountMarkedPrice {

  static private void Discount(int d1, int mp){
    float a=0.0f;
    System.out.println("Discount: "+d1+"%");
    a = (float)(mp*(1.0-(d1/100.0)));
    System.out.println("Amount after discount: Rs."+a);
  }

  static private void Discount(int d1, int d2, int mp){
    float a=0.0f;
    System.out.println("Discount 1: "+d1+"%");
    System.out.println("Discount 2: "+d2+"%");
    a = (float)(mp*(1.0-(d1/100.0))*(1.0-(d2/100.0)));
    System.out.println("Amount after discount: Rs."+a);
  }

  static private void Discount(int d1, int d2, int d3, int mp){
    float a=0.0f;
    System.out.println("Discount 1: "+d1+"%");
    System.out.println("Discount 2: "+d2+"%");
    System.out.println("Discount 3: "+d3+"%");
    a = (float)(mp*(1.0-(d1/100.0))*(1.0-(d2/100.0))*(1.0-(d3/100.0)));
    System.out.println("Amount after discount: Rs."+a);
  }

  public static void main(String[] args) {
    int d1=0, d2=0, d3=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter the Marked Price: ");
    int mp = sc.nextInt();
    System.out.println("\nEnter A for single discount");
    System.out.println("Enter B for double discount");
    System.out.println("Enter C for triple discount");
    System.out.println("Enter your choice: ");
    char ch = sc.next().charAt(0);
    switch(ch){
      case 'A':
      System.out.println("\nMarked Price: Rs."+mp);
      System.out.println("Enter discount: ");
      d1 = sc.nextInt();
      Discount(d1, mp);
      break;

      case 'B':
      System.out.println("\nMarked Price: Rs."+mp);
      System.out.println("Enter first discount: ");
      d1 = sc.nextInt();
      System.out.println("Enter second discount: ");
      d2 = sc.nextInt();
      Discount(d1, d2, mp);
      break;

      case 'C':
      System.out.println("\nMarked Price: Rs."+mp);
      System.out.println("Enter first discount: ");
      d1 = sc.nextInt();
      System.out.println("Enter second discount: ");
      d2 = sc.nextInt();
      System.out.println("Enter third discount: ");
      d3 = sc.nextInt();
      Discount(d1, d2, d3, mp);
      break;

      default:
      System.out.println("Invalid choice!");
    }
    sc.close();
  }
}