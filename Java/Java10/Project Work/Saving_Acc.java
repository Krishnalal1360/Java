import java.util.Scanner;

public class Saving_Acc {

  static private String n="", t="";
  static private long an=0l;
  static float b=0.0f, d=0.0f, w=0.0f;

  static public void deposit(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Amount to Deposit: ");
    d = sc.nextFloat();
    b = b+d;
  }

  static public void withdraw(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Amount to Withdraw: ");
    w = sc.nextFloat();
    if(w > b){
      System.out.println("\nYour Balance is below Withdraw Amount!");
    }else{
      b = b-w;
    }
  }

  static public void display(){
    System.out.println("\nAccount Holder\'s Name: "+n);
    System.out.println("Account Type: "+t);
    System.out.println("Account Number: "+an);
    System.out.println("Balance: Rs."+b);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Account Holder\'s Name: ");
    n = sc.nextLine();
    System.out.println("Enter Account Type: ");
    t = sc.nextLine();
    System.out.println("Enter Account Number: ");
    an = sc.nextLong();
    System.out.println("Enter Account Balance: ");
    b = sc.nextFloat();
    deposit();
    withdraw();
    display();
    deposit();
    withdraw();
    display();
    sc.close();
  }
}