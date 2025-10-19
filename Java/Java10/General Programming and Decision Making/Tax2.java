import java.util.Scanner;
public class Tax2 {
  public static void main(String[] args) {
    double s, t=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your salary: ");
    s=sc.nextDouble();
    if(s<=100000){
      t=0.0;
    }else if(s>100000 && s<=150000){
      t=0.10*s;
    }else if(s>150000 && s<=250000){
      t=5000.0+(0.20*s);
    }else{
      t=25000.0+(0.30*s);
    }
    System.out.println("Income Tax: Rs."+t);
    sc.close();
  }
}
