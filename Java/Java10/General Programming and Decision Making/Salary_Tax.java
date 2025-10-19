import java.util.Scanner;
public class Salary_Tax {
  public static void main(String[] args) {
    String s1="", s2="";
    int a=0;
    double bs=0.0d, hra=0.0d, pf=0.0d, epf=0.0d, da=0.0d, gs=0.0d, ns=0.0d;
    char g='\u0000';
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter employee name: ");
    s1=sc.nextLine();
    System.out.println("Enter employee number: ");
    s2=sc.next();
    System.out.println("Enter basic salary: ");
    bs=sc.nextDouble();
    System.out.println("Enter age: ");
    a=sc.nextInt();
    System.out.println("Enter gender: ");
    g=sc.next().charAt(0);
    System.out.println("Employee name: "+s1);
    System.out.println("Employee number: "+s2);
    System.out.println("Basic Salary: "+bs);
    System.out.println("Age: "+a);
    System.out.println("Gender: "+g);
    da=0.10*bs;
    hra=0.40*bs;
    pf=0.12*bs;
    epf=0.02*bs;
    gs=bs+da+hra;
    ns=gs-(pf+epf);
    System.out.println("Dearness Allowance: Rs."+da);
    System.out.println("House Rent Allowance: Rs."+hra);
    System.out.println("Provided Fund: Rs."+pf);
    System.out.println("Employee Provided Fund: Rs."+epf);
    System.out.println("Gross Salary: Rs."+gs);
    System.out.println("Net Salary: Rs."+ns);
    if(g=='M'){
      if(gs<=150000){
        System.out.println("You are Income Tax payer!!");
      }else{
        System.out.println("No Income Tax!");
      }
    }else{
      if(gs<=200000){
        System.out.println("No Income Tax!");
      }else{
        System.out.println("You are Income Tax payer!!");
      }
    }
    sc.close();
  }
}