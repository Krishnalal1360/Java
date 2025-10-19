import java.util.Scanner;
public class Series20 {
  public static void main(String[] args) {
    int n;
    float s1=0.0f, s=0.0f, c=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s1=(float)((i+c)/(i*i));
      c=c+1.0f;
      s=s+s1;
    }
    System.out.println("Term is: "+s1);
    System.out.println("Sum of the series is: "+s);
    sc.close();
  }
}