import java.util.Scanner;

public class Calculate {

  private int num=0, f=1, rev=0;

  private Calculate(int n){
    this.num = n;
  }

  private int prime(){
    if(num < 2){
      f = 0;
      return f;
    }else{
      for(int i=2;i<=num/2;i++){
        if(num%i == 0){
          f = 0;
          break;
        }
      }
      return f; 
    }
  }

  private int reverse(){
    int dup=num, r=0;
    while(dup > 0){
      r = dup%10;
      rev = rev*10+r;
      dup = dup/10;
    }
    return rev;
  }

  private void display(){
    if((f == 1) && (num == rev)){
      System.out.println("Number "+num+" is prime palindrome!");
    }else{
      System.out.println("Number "+num+" is not prime palindrome!");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a positive number: ");
    int n = sc.nextInt();
    Calculate ob1 = new Calculate(n);
    int r = ob1.prime();
    if(r == 1){
      System.out.println("Number "+n+" is prime!");
    }else{
      System.out.println("Number "+n+" is not prime!");
    }
    r = ob1.reverse();
    System.out.println("Reverse of "+n+" is "+r);
    ob1.display();
    sc.close();
  }
}