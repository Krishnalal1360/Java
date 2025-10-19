import java.util.Scanner;
import java.lang.Math;
public class Series29 {
  public static void main(String[] args) {
    int a, n;
    float s=0.0f, s1=0.0f, s2=0.0f, c1=1.0f, c2=1.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1=(float)(Math.pow(a,c1)/c2);
        c1=c1+2.0f;
        c2=c2+4.0f;
        s=s+s1;
      }else{
        s2=-((float)(Math.pow(a,c1)/c2));
        c1=c1+2.0f;
        c2=c2+4.0f;
        s=s+s2;
      }
    }
    if(n%2!=0){
      System.out.println("Odd term: "+s1);
    }else{
      System.out.println("Even term: "+s2);
    }
    System.out.println("Sum of series: "+s);
    sc.close();
  }
}