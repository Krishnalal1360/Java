import java.util.Scanner;
import java.lang.Math;
public class Armstrong {
  public static void main(String[] args) {
    int n=0, d=0, r=0, s=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      s=s+(int)(Math.pow(r,3));
      d=d/10;
    }
    if(s==n){
      System.out.println("n="+n+" is Armstrong!");
    }
    else{
      System.out.println("n="+n+" is not Armstrong!");
    }
    sc.close();
  }
}
