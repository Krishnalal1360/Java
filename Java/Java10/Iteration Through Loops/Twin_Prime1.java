import java.util.Scanner;
public class Twin_Prime1 {
  public static void main(String[] args) {
    int a, b, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    if(a<=1 || b<=1 || a>=b){
      System.out.println("Invalid input!");
      System.out.println("First must be less than Second!");
      System.out.println("Both must be greater than 1!");
    }else{
      for(int i=2;i<=a/2;i++){
        if(a%i==0 || b%i==0 || ((b-a)!=2)){
          c=c+1;
          System.out.println("a="+a+" and b="+b+" are not prime!");
          break;
        }
      }
      if(c==0){
        System.out.println("a="+a+" and b="+b+" are prime!");
      }
    }
    sc.close();
  }
}