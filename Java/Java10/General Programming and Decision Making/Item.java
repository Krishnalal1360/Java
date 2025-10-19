import java.util.Scanner;
public class Item {
  public static void main(String[] args) {
    double a;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your amount: ");
    a=sc.nextDouble();
    if(a<100){
      System.out.println("No Gift!");
      System.out.println("Thank you!!");
    }else{
      if(a>=100 && a<=500){
        System.out.println("A key ring!");
        System.out.println("Thank you!!");
      }else if(a>500 && a<=1000){
        System.out.println("A leather purse!");
        System.out.println("Thank you!!");
      }else{
        System.out.println("A pocket calculator!");
        System.out.println("Thank you!!");
      }
    }
    sc.close();
  }
}
