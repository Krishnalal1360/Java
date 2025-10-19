import java.util.Scanner;
public class Series18 {
  public static void main(String[] args) {
    int n;
    double s1=0.0, s=0.0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s1=1.0;
      for(int j=1;j<=i;j++){
        s1=s1*j;
      }
      s=s+s1;
    }
    System.out.println("Term is: "+s1);
    System.out.println("Sum of series is: "+s);
    sc.close();
  }
}