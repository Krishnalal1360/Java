import java.util.Scanner;
public class Gross_Net {
  public static void main(String[] args) {
    double bs, da=0.0d, sa=0.0d, gs=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Basic Salary: ");
    bs=sc.nextDouble();
    if(bs<=10000){
      da=0.10*bs;
      sa=0.05*bs;
      gs=bs+da+sa;
      System.out.println("Gross Salary: Rs."+gs);
    }else if(bs>10000 && bs<=20000){
      da=0.12*bs;
      sa=0.08*bs;
      gs=bs+da+sa;
      System.out.println("Gross Salary: Rs."+gs);
    }else if(bs>20000 && bs<=30000){
      da=0.15*bs;
      sa=0.10*bs;
      gs=bs+da+sa;
      System.out.println("Gross Salary: Rs."+gs);
    }else{
      da=0.20*bs;
      sa=0.12*bs;
      gs=bs+da+sa;
      System.out.println("Gross Salary: Rs."+gs);
    }
    System.out.println("BS"+"\t\tDA"+"\t\tSA"+"\t\tGS");
    System.out.println(bs+"\t\t"+da+"\t\t"+sa+"\t\t"+gs);
    sc.close();
  }
}
