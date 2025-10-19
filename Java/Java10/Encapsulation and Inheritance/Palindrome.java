import java.util.Scanner;

class number{

  private int num;

  public number(){
    num = 0;
  }

  public int reverse(int num){
    this.num = num;
    int rev = 0, r=0;
    while(num > 0){
      r = num%10;
      rev = rev*10+r;
      num = num/10;
    }
    return rev;
  }

  public void palindrome(){
    int rev = reverse(num);
    System.out.println("\nOriginal number: "+num);
    System.out.println("Reverse number: "+rev);
    if(num == rev){
      System.out.println("\nNumber "+num+" is palindrome");
    }else{
      System.out.println("\nNumber "+num+" is not palindrome");
    }
  }

}

public class Palindrome extends number{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Palindrome ob1 = new Palindrome();
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    int rev = ob1.reverse(n);
    System.out.println("\nReverse of "+n+" is "+rev);
    ob1.palindrome();
    sc.close();
  }
}