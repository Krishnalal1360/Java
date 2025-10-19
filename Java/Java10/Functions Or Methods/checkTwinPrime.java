import java.util.Scanner;
public class checkTwinPrime {

  static private boolean check(int a, int b){
    for(int i=2;i<=a/2;i++){
      if(a%i == 0){
        return false;
      }
    }
    for(int i=2;i<=b/2;i++){
      if(b%i == 0){
        return false;
      }
    }
    if(b-a != 2){
      return false;
    }else{
      return true;
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nFirst number must be less than Second number");
    System.out.println("Enter first number: ");
    int a = sc.nextInt();
    System.out.println("Enter second number: ");
    int b = sc.nextInt();
    if(a >= b){
      System.out.println("\nInvalid numbers!");
    }else{
      boolean r = check(a, b);
      if(r == true){
        System.out.println(a+" and "+b+" are Twin Prime!");
      }else{
        System.out.println(a+" and "+b+" are not Twin Prime!");
      }
    }
    sc.close();
  }
}