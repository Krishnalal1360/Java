import java.util.Scanner;
public class Series19 {
  public static void main(String[] args) {
    int n;
    float s1=0.0f, s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s1=(float)(i/(i+1.0));
      s=(float)(s+s1);
    }
    System.out.println("Term is: "+s1);
    System.out.println("Sum of the series is: "+s);
    sc.close();
  }
}
