import java.util.Scanner;
public class Palindrome {
  public static void main(String[] args) {
    int n=0, d=0, r=0, rev=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      rev=rev*10+r;
      d=d/10;
    }
    if(rev==n){
      System.out.println("n="+n+" is palindome!");
    }else{
      System.out.println("n="+n+" is not palindrome!");
    }
    sc.close();
  }
}
