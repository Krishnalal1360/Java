import java.util.Scanner;
public class Bill {
  public static void main(String[] args) {
    String cn1,cn2;
    int u;
    double ma=0.0d, ta=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Consumer Number: ");
    cn1=sc.nextLine();
    System.out.println("Enter Consumer Name: ");
    cn2=sc.nextLine();
    System.out.println("Enter Units Consumed: ");
    u=sc.nextInt();
    System.out.println("\t\tWest Bengal Electricity Board");
    System.out.println("\t\t\tMoney Receipt");
    System.out.println("Consumer Number: "+cn1);
    System.out.println("Consumer Name: "+cn2);
    System.out.println("Units consumed: "+u);
    if(u<=100){
      ma=u*4.80;
    }else if(u>100 && u<=300){
      ma=(100*4.80)+((u-100)*5.50);
    }else if(u>300 && u<=600){
      ma=(100*4.80)+(200*5.50)+((u-300)*6.80);
    }else{
      ma=(100*4.80)+(200*5.50)+(300*6.80)+((u-600)*7.50);
    }
    System.out.println("Monthly Amount: Rs."+ma);
    ta=3.0*ma;
    System.out.println("Amount to be paid Quarterly: Rs."+ta);
    sc.close();
  }
}
