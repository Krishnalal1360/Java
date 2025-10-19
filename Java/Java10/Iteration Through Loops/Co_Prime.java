import java.util.Scanner;
public class Co_Prime {
  public static void main(String[] args) {
    int a, b, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Enter second number: ");
    b = sc.nextInt();
    if(a<b){
      for(int i=2;i<=a/2;i++){
        if(a%i==0 && b%i==0){
          c=c+1;
          break;
        }
      }
      if(b%a==0){
        c=c+1;
      }
      if(c==0){
        System.out.println("a="+a+",b="+b+" are Co-Prime!");
      }else{
        System.out.println("a="+a+",b="+b+" are not Co-Prime!");
      }
    }else{
      System.out.println("First should be less than Second!");
    }
    sc.close();
  }
}
