import java.util.Scanner;
public class Series23 {
  public static void main(String[] args) {
    int a, n;
    float s=0.0f, s1=1.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s1=1.0f;
      for(int j=1;j<=i;j++){
        s1=s1*j;
      }
      s=s+((float)(a/s1));
    }
    System.out.println("Sum of the series: "+s);
    sc.close();
  }
}