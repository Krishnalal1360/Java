import java.util.Scanner;
public class checkPrime {

  static private int check(int n){
    if(n < 2){
      return 0;
    }else if((n == 2) || (n == 3)){
      return 1;
    }else{
      for(int i=2;i<=n/2;i++){
        if(n%i == 0){
          return 0;
        }
      }
      return 1;
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    int c = check(n);
    if(c == 1){
      System.out.println("Number "+n+" is prime!");
    }else{
      System.out.println("Number "+n+" is not prime!");
    }
    sc.close();
  }
}