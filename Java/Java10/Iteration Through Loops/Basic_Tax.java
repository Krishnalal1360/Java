import java.util.Scanner;
public class Basic_Tax {
  public static void main(String[] args) {
    int n=0;
    String st="";
    double b=0.0d, da=0.0d, hr=0.0d, s=0.0d, t=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of employees: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      sc.nextLine();
      System.out.println("Enter name: ");
      st = sc.nextLine();
      System.out.println("Enter basic pay: ");
      b = sc.nextDouble();
      if(b<=2000){
        System.out.println("GRADE IV BASIC");
        da=0.30*b;
        hr=0.15*b;
        s=b+da+hr;
        System.out.println("************************************************************");
        System.out.println("Name"+"\t\t\t"+"Dearness Allowance"+"\t"+"House Rent"+"\t"+"Salary");
        System.out.println(st+"\t\t"+da+"\t\t\t"+hr+"\t\t"+s);
      }else if(b>2000 && b<=5000){
        System.out.println("GRADE III BASIC");
        da=0.30*b;
        hr=0.20*b;
        s=b+da+hr;
        System.out.println("************************************************************");
        System.out.println("Name"+"\t\t\t"+"Dearness Allowance"+"\t"+"House Rent"+"\t"+"Salary");
        System.out.println(st+"\t\t"+da+"\t\t\t"+hr+"\t\t"+s);
      }else if(b>5000 && b<=10000){
        System.out.println("GRADE II BASIC");
        da=0.40*b;
        hr=0.25*b;
        s=b+da+hr;
        System.out.println("************************************************************");
        System.out.println("Name"+"\t\t\t"+"Dearness Allowance"+"\t"+"House Rent"+"\t"+"Salary");
        System.out.println(st+"\t\t"+da+"\t\t\t"+hr+"\t\t"+s);
      }else if(b>10000){
        System.out.println("GRADE I BASIC");
        da=0.40*b;
        hr=0.30*b;
        s=b+da+hr;
        System.out.println("************************************************************");
        System.out.println("Name"+"\t\t\t"+"Dearness Allowance"+"\t"+"House Rent"+"\t"+"Salary");
        System.out.println(st+"\t\t"+da+"\t\t\t"+hr+"\t\t"+s);
      }
      if(b>50000){
        t=0.30*s;
        s=s-t;
        System.out.println("Tax: Rs."+t);
        System.out.println("Salary after tax: Rs."+s);
      }
    }
    sc.close();
  }
}