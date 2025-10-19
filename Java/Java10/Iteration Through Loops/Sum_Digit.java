import java.util.Scanner;
public class Sum_Digit {
  public static void main(String[] args) {
    int n=0, d=0, r=0, s=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      s=s+r;
      d=d/10;
    }
    System.out.println("Sum of digits of "+n+" is "+s);
    sc.close();
  }
}