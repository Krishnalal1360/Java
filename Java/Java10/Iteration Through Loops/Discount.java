import java.util.Scanner;
public class Discount {
  public static void main(String[] args) {
    int n=0;
    String s="";
    double a=0.0d, dc=0.0d, na=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of customer: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      System.out.println("Enter your Name: ");
      sc.nextLine();
      s = sc.nextLine();
      System.out.println("Enter ticket amount: ");
      a = sc.nextDouble();
      if(a<=25000){
        dc=0.02*a;
        na=a-dc;
        System.out.println("************************************************************");
        System.out.println("S.NO.\t"+"\tName"+"\tTicket Charge"+"\tDiscount"+"\tNet Amount");
        System.out.println(i+"\t\t"+s+"\t"+a+"\t\t"+dc+"\t\t"+na);
      }else if(a>25000 && a<35000){
        dc=0.10*a;
        na=a-dc;
        System.out.println("************************************************************");
        System.out.println("S.NO.\t"+"\tName"+"\tTicket Charge"+"\tDiscount"+"\tNet Amount");
        System.out.println(i+"\t\t"+s+"\t"+a+"\t\t"+dc+"\t\t"+na);
      }else if(a>35000 && a<=55000){
        dc=0.12*a;
        na=a-dc;
        System.out.println("************************************************************");
        System.out.println("S.NO.\t"+"\tName"+"\tTicket Charge"+"\tDiscount"+"\tNet Amount");
        System.out.println(i+"\t\t"+s+"\t"+a+"\t\t"+dc+"\t\t"+na);
      }else if(a>55000 && a<=70000){
        dc=0.16*a;
        na=a-dc;
        System.out.println("************************************************************");
        System.out.println("S.NO.\t"+"\tName"+"\tTicket Charge"+"\tDiscount"+"\tNet Amount");
        System.out.println(i+"\t\t"+s+"\t"+a+"\t\t"+dc+"\t\t"+na);
      }else{
        dc=0.18*a;
        na=a-dc;
        System.out.println("************************************************************");
        System.out.println("S.NO.\t"+"\tName"+"\tTicket Charge"+"\tDiscount"+"\tNet Amount");
        System.out.println(i+"\t\t"+s+"\t"+a+"\t\t"+dc+"\t\t"+na);
      }
    }
    sc.close();
  }
}