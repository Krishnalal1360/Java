import java.util.Scanner;
public class Shares {
  public static void main(String[] args) {
    int s1, s2, ts, nv, dp, d, tnv;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter total number of shares: ");
    ts=sc.nextInt();
    System.out.println("Enter nominal value: ");
    nv=sc.nextInt();
    System.out.println("Enter dividend percent: ");
    dp=sc.nextInt();
    System.out.println("Enter dividend: ");
    d=sc.nextInt();
    s1=(d*100)/(nv*dp);
    s2=ts-s1;
    tnv=s1*nv;
    System.out.println("Number of shares purchased: "+s1);
    System.out.println("Total dividend of shares purchased: "+tnv);
    System.out.println("Number of shares left to purchase: "+s2);
    sc.close();
  }
}
