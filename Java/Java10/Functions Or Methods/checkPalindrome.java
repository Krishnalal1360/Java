import java.util.Scanner;
public class checkPalindrome {

  static private int reverse(int n){
    int r=0, rev=0;
    while(n > 0){
      r = n%10;
      rev = rev*10+r;
      n = n/10;
    }
    return rev;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    int rev = reverse(n);
    if(n == rev){
      System.out.println("Number "+n+" is palindrome!");
    }else{
      System.out.println("Number "+n+" is not palindrome!");
    }
    sc.close();
  }
}