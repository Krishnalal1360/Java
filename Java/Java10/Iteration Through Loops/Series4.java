import java.util.Scanner;
public class Series4 {
  public static void main(String[] args) {
    int n;
    float f, s=1.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=2;i<=n;i++){
      f=1.0f;
      for(int j=1;j<=i;j++){
        f=f*j;
      }
      System.out.println(f);
      s+=(1.0/f);
      System.out.println(s);
    }
    System.out.println("sum="+s);
    sc.close();
  }
}
