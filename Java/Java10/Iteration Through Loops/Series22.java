import java.util.Scanner;
import java.lang.Math;
public class Series22 {
  public static void main(String[] args) {
    int a, n;
    float s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s=s+(float)(Math.pow(a,i)/i);
    }
    System.out.println("Sum of the series: "+s);
    sc.close();
  }
}