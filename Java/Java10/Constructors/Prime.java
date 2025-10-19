import java.util.Scanner;

public class Prime {

  private int a;

  private Prime(){
    this.a = 0;
  }

  private void input(int n){
    this.a = n;
  }

  private void display(){
    int f=0;
    if(a < 2){
      System.out.println(a+" is not prime!");
    }else{
      for(int i=2;i<=a/2;i++){
        if(a%i == 0){
          f = 1;
          break;
        }
      }
      if(f == 0){
        System.out.println(a+" is prime!");
      }else{
        System.out.println(a+" is not prime!");
      }
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Prime ob = new Prime();
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    ob.input(n);
    ob.display();
    sc.close();
  }
}