import java.util.Scanner;

class number{

  private int n;

  public void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    n = sc.nextInt();
  }

  public void prime(){
    if(n < 2){
      System.out.println("\nNumber "+n+" is not prime!");
    }else{
      int f=0;
      for(int i=2;i<=n/2;i++){
        if(n%i == 0){
          f = 1;
          break;
        }
      }
      if(f == 0){
        System.out.println("\nNumber "+n+" is prime!");
      }else{
        System.out.println("\nNumber "+n+" is not prime!");
      }
    }
  }
}

public class Prime extends number {
  public static void main(String[] args) {
    number ob1 = new number();
    ob1.input();
    ob1.prime();
  }
}