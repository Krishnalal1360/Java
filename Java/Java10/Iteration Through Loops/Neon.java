import java.util.Scanner;
import java.lang.Math;
public class Neon {
  public static void main(String[] args) {
    int n, s=0, r=0, d=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    s = (int)(Math.pow(n,2));
    while(s>0){
      r=s%10;
      d=d+r;
      s=s/10;
    }
    if(d==n){
      System.out.println("n="+n+" is neon");
    }
    else{
      System.out.println("n="+n+" is not neon");
    }
    sc.close();
  }
}
