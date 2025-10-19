import java.util.Scanner;
import java.lang.Math;
public class Series21 {
  public static void main(String[] args) {
    int n;
    float s=0.0f, s1=0.0f, s2=0.0f, c1=1.0f, c2=0.0f, c3=2.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1=(float)((Math.pow(2.0,c1))+c2);
        s1=(float)(s1/(s1+1.0f));
        c1=c1+1.0f;
        c2=c2+2.0f;
        s=s+s1;
      }else{
        s2=(float)(Math.pow(2.0,c3));
        s2=-((float)(s2/(s2+1.0f)));
        c3=c3+1.0f;
        s=s+s2;
      }
    }
    if(n%2!=0){
      System.out.println("Odd term: "+s1);
    }else{
      System.out.println("Even term: "+s2);
    }    
    System.out.println("Sum of the series is: "+s);
    sc.close();
  }
}