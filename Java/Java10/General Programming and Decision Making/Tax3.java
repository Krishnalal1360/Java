import java.util.Scanner;
import java.lang.Math;
public class Tax3 {
  public static void main(String[] args) {
    double p, ci=0.0d, amt=0.0d;
    int n, ag;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter principal: ");
    p=sc.nextInt();
    System.out.println("Enter term in years: ");
    n=sc.nextInt();
    System.out.println("Enter age: ");
    ag=sc.nextInt();
    if(ag>=60){
      System.out.println("You're Senior Citizen!");
      if(n<=1){
        amt=p*Math.pow((1.0+(8.0/100.0)),n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }else if(n<=2){
        amt=p*Math.pow((1.0+(9.0/100.0)),n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }else if(n<=3){
        amt=p*Math.pow((1.0+(10.0/100.0)),n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }else{
        amt=p*Math.pow((1.0+(11.0/100.0)),n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }
    }else{
      System.out.println("You're General!");
      if(n<=1){
        amt=p*Math.pow((1.0+(7.5/100.0)), n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }else if(n<=2){
        amt=p*Math.pow((1.0+(8.5/100.0)), n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }else if(n<=3){
        amt=p*Math.pow((1.0+(9.5/100.0)), n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }else{
        amt=p*Math.pow((1.0+(10.0/100.0)), n);
        ci=amt-p;
        System.out.println("Amount: Rs."+amt);
        System.out.println("Compound Interest: Rs."+ci);
      }
    }
    System.out.println("***********************************************************");
    System.out.println("Amount Deposited\tTerm\tAge\tInterest earned\t\tAmount Paid");
    System.out.println(p+"\t\t\t"+n+"\t"+ag+"\t"+ci+"\t\t\t"+amt);
    sc.close();
  }
}