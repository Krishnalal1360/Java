import java.util.Scanner;
import java.lang.System;
public class Series13 {
  public static void main(String[] args) {
    int n=0; 
    double s1=0.0d, s2=0.0d, c1=0.0d, c2=9.0d, s=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1=9.0-c1;
        c1=c1+1.0;
        s=s+s1;
      }else{
        s2=(c2*10.0)+9.0;
        c2=c2-1.0;
        s=s+s2;
      }
    }
    if(n%2!=0){
      System.out.println("Odd term="+s1);
    }else{
      System.out.println("Even term="+s2);
    }
    System.out.println("Sum of series="+s);
    sc.close();
  }
}