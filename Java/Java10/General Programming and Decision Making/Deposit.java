import java.util.Scanner;
public class Deposit {
  public static void main(String[] args) {
    String choice="";
    double p=0.0d, r=0.0d, n=0.0d, a=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter fixed for Fixed Deposit");
    System.out.println("Enter term for Term Deposit");
    System.out.println("Enter recurring for Recurring Deposit: ");
    System.out.println("Enter your choice: ");
    choice=sc.next();
    switch(choice){
      case "fixed": 
                    double si=0.0d;
                    System.out.println("Enter principal: ");
                    p=sc.nextDouble();
                    System.out.println("Enter rate: ");
                    r=sc.nextDouble();
                    System.out.println("Enter time in years: ");
                    n=sc.nextDouble();
                    si=(p*r*n)/100.0;
                    a=p+si;
                    System.out.println("Simple Interest: Rs."+si);
                    System.out.println("Amount: Rs."+a);
                    break;
      case "term":
                    double ci=0.0d;
                    System.out.println("Enter principal: ");
                    p=sc.nextDouble();
                    System.out.println("Enter rate: ");
                    r=sc.nextDouble();
                    System.out.println("Enter time in years: ");
                    n=sc.nextInt();
                    int ch;
                    System.out.println("Enter 1 for quarterly");
                    System.out.println("Enter 2 for half yearly");
                    System.out.println("Enter 3 for yearly");
                    System.out.println("Enter your choice: ");
                    ch=sc.nextInt();
                    switch(ch){
                      case 1:
                              n=4.0*n;
                              r=r/4.0;
                              break;
                      case 2:
                              n=2.0*n;
                              r=r/2.0;
                              break;
                      case 3:
                              n=1.0*n;
                              r=1.0*r;
                              break;
                      default:
                              System.out.println("Invalid choice");
                    }
                    a=p*Math.pow(1+(r/100.0),n);
                    ci=a-p;
                    System.out.println("Compound Interest: Rs."+ci);
                    System.out.println("Maturity Amount: Rs."+a);
                    break;
      case "recurring":
                    System.out.println("Enter principal/monthly installment: ");
                    p=sc.nextDouble();
                    System.out.println("Enter rate: ");
                    r=sc.nextDouble();
                    System.out.println("Enter time in months: ");
                    n=sc.nextDouble();
                    a=(p*n)+(p*(n*(n+1.0)/2.0))*(r/100.0)*(1/12.0);
                    System.out.println("Maturity Amount: Rs."+a);
                    break;
      default:
                    System.out.println("Invalid choice");
    }
    sc.close();
  }
}
