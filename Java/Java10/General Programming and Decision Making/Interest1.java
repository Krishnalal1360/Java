import java.util.Scanner;
public class Interest1 {
  public static void main(String[] args) {
    double p=0.0d, r=0.0d, ci=0.0d, a=0.0d;
    int choice;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter principal: ");
    p=sc.nextDouble();
    System.out.println("Enter rate of interest: ");
    r=sc.nextDouble();
    System.out.println("Enter 1 to calculate C.I for first year: ");
    System.out.println("Enter 2 to calculate C.I for second year: ");
    System.out.println("Enter 3 to calculate C.I for third year: ");
    System.out.println("Enter your choice: ");
    choice=sc.nextInt();
    switch(choice){
      case 1:
              a=p*Math.pow((1.0+(r/100.0)),1.0);
              System.out.println("Amount after first year: Rs."+a);
              ci=a-p;
              System.out.println("Compound Interest for first year: Rs."+ci);
              break;
      case 2:
              a=p*Math.pow((1.0+(r/100.0)),2.0);
              System.out.println("Amount after second year: Rs."+a);
              ci=a-p;
              System.out.println("Compound Interest for second year: Rs."+ci);
              break;
      case 3:
              a=p*Math.pow((1.0+(r/100.0)),3.0);
              System.out.println("Amount after third year: Rs."+a);
              ci=a-p;
              System.out.println("Compound Interest for third year: Rs."+ci);
              break;
      default:
              System.out.println("Invalid choice");
    }
    sc.close();
  }
}
