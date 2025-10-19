import java.util.Scanner;
public class incomeTax {

  static void Tax(String st, int in){
    float tax=0.0f;
    System.out.println("\nName: "+st);
    System.out.println("Income: Rs."+in);
    if(in <= 50000){
      tax = 0.0f;
    }else if((in > 50000) && (in <= 100000)){
      tax = (float)(0.10*in);
    }else if((in > 100000) && (in <= 150000)){
      tax = (float)(5000.0+(0.20*in));
    }else{
      tax = (float)(15000.0+(0.30*in));
    }
    System.out.println("Income Tax: Rs."+tax);
  }
  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter your name: ");
    String st = sc.nextLine();
    System.out.println("\nEnter your income: ");
    int in = sc.nextInt();
    Tax(st, in);
    sc.close();
  }
}