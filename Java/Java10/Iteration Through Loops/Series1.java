import java.util.Scanner;
public class Series1 {
  public static void main(String[] args) {
    int a, n;
    float s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    for(int i=2;i<=n;i++){
      s+=(a*1.0/i*1.0);
    }
    System.out.println("sum="+s);
    sc.close();
  }
}
