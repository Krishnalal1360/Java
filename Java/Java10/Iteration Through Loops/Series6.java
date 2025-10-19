import java.util.Scanner;
public class Series6 {
  public static void main(String[] args) {
    int n=0;
    float s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s+=((i+(i+1.0))/((i+1.0)*(i+2.0)));
    }
    System.out.println("sum="+s);
    sc.close();
  }
}
