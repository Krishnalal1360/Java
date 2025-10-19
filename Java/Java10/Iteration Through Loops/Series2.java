import java.util.Scanner;
public class Series2 {
  public static void main(String[] args) {
    int a, n;
    float s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    for(int i=1;i<=n;i=i+2){
      s=(s+(a+i)/(i+1.0f));
    }
    System.out.println("sum="+s);
    sc.close();
  }
}
