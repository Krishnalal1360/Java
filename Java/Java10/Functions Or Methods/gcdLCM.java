import java.util.Scanner;
public class gcdLCM {

  static private int GCD(int a, int b){
    int gcd=0;
    for(int i=1;i<=a;i++){
      if((a%i == 0) && (b%i == 0)){
        gcd = i;
      }
    }
    return gcd;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nFirst number can be either less than or equal to Second number");
    System.out.println("Enter first number: ");
    int a = sc.nextInt();
    System.out.println("Enter second number: ");
    int b = sc.nextInt();
    if(a > b){
      System.out.println("\nInvalid numbers!");
    }else{
      System.out.println("\nFirst number: "+a);
      System.out.println("Second number: "+b);
      int gcd = GCD(a, b);
      System.out.println("\nGCD of "+a+" and "+b+" is "+gcd);
      int lcm = (a*b)/gcd;
      System.out.println("LCM of "+a+" and "+b+" is "+lcm);
    }
    sc.close();
  }
}