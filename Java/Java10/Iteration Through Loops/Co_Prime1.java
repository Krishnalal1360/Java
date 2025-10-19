import java.util.Scanner;
public class Co_Prime1 {
  public static void main(String[] args) {
    int a, b, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    if(a<=0 || b<=0 || a>=b){
      System.out.println("Invalid Input!");
      System.out.println("First must be less than Second!");
      System.out.println("Both must be greater than 0!");
    }else{
      for(int i=2;i<=a/2;i++){
        if((a%i==0 && b%i==0)){
          c=c+1;
          break;
        }
      }
      if(b%a==0){
        c=c+1;
      }
      if(c==0){
        System.out.println("a="+a+" and b="+b+" are co-prime!");
      }else{
        System.out.println("a="+a+" and b="+b+" are not co-prime!");
      }
    }
    sc.close();
  }
}