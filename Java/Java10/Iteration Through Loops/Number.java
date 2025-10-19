import java.util.Scanner;
public class Number {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    while(n!=0){
      if(n%2==0){
        System.out.println("n="+n+" is even!");
        break;
      }else{
        System.out.println("n="+n+" is odd!");
        break;
      }
    }
    if(n==0){
      System.out.println("Zero is not allowed!");
    }
    sc.close();
  }
}
