import java.util.Scanner;

class number{

  private int n;
  private long f;

  public void input(){
    @SuppressWarnings("resource") 
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
  }

  public void fact(){
    f=1;
    for(int i=2;i<=n;i++){
      f = f*i;
    }
    System.out.println("\nFactorial of "+n+" is "+f);
  }

}

public class Factorial extends number {
  public static void main(String[] args) {
    number ob1 = new number();
    ob1.input();
    ob1.fact();
  }
}