import java.util.Scanner;
import java.lang.Math;
public class Series5 {
  public static void main(String[] args) {
    int a=0, n=0, j=0;
    float s=0.0f, s1=0.0f, s2;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    s=s+1.0f;
    for(int i=2;i<=n;i++){
      s1=(float)(Math.pow(a,2));
      j=i-1;
      s2=1.0f;
      while(j>0){
        s2=s2*j;
        j=j-1;
      }
      s=s+(s1/s2);
    }
    System.out.println("sum="+s);
    sc.close();
  }
}
