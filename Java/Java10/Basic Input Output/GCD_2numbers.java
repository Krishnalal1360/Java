import java.util.Scanner;
public class GCD_2numbers {
  public static void main(String[] args) {
    int gcd=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter first number: ");
    int a = sc.nextInt();
    System.out.println("Enter second number: ");
    int b = sc.nextInt();

    if(a <= b){
      System.out.println("\nFirst number: "+a);
      System.out.println("Second Number: "+b);
      if(b%a == 0){
        System.out.println("GCD of "+a+" and "+b+" is "+a);
      }else{
        for(int i=2;i<=a/2;i++){
          if((a%i == 0) && (b%i == 0)){
            gcd = i;
          }
        }
        if(gcd == 0){
          System.out.println("GCD of "+a+" and "+b+" is 1");
        }else{
          System.out.println("GCD of "+a+" and "+b+" is "+gcd);
        }
      }
    }else{
      System.out.println("\nFirst Number should be less than or equal to Second Number!");
    }
    sc.close();
  }
}