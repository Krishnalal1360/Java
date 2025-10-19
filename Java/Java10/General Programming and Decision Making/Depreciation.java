import java.util.Scanner;
public class Depreciation {
  public static void main(String[] args) {
    byte ch=0;
    double c=0.0d, dp=0.0d, a=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the initial cost: ");
    c = sc.nextDouble();
    System.out.println("Enter 1 for one year old");
    System.out.println("Enter 2 for two year old");
    System.out.println("Enter 3 for three year old");
    System.out.println("Enter 4 for four year old");
    System.out.println("Enter 5 for more than four year old");
    System.out.println("Enter your choice: ");
    ch = sc.nextByte();
    switch(ch){
      case 1: 
              dp=0.10*c;
              a=c-dp;
              System.out.println("Depreciatied cost: Rs."+dp);
              System.out.println("Amount after depreciation: Rs."+a);
              break;
      case 2: 
              dp=0.20*c;
              a=c-dp;
              System.out.println("Depreciatied cost: Rs."+dp);
              System.out.println("Amount after depreciation: Rs."+a);
              break;
      case 3: 
              dp=0.30*c;
              a=c-dp;
              System.out.println("Depreciatied cost: Rs."+dp);
              System.out.println("Amount after depreciation: Rs."+a);
              break;
      case 4: 
              dp=0.50*c;
              a=c-dp;
              System.out.println("Depreciatied cost: Rs."+dp);
              System.out.println("Amount after depreciation: Rs."+a);
              break;
      case 5: 
              dp=0.60*c;
              a=c-dp;
              System.out.println("Depreciatied cost: Rs."+dp);
              System.out.println("Amount after depreciation: Rs."+a);
              break;
      default: 
              System.out.println("Invalid choice");
    }
    sc.close();
  }
}