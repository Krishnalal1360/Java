import java.util.Scanner;
public class Series17 {
  public static void main(String[] args) {
    int n=0; 
    double s=0.0d, s1=0.0d, s2=1.0d, c1=1.0d, c2=2.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1=c1;
        c1=c1+1.0;
        s=s+s1;
      }else{
        s2=1.0d;
        for(int j=1;j<=c2;j++){
          s2=s2*j;
        }
        c2=c2+1.0;
        s=s+s2;
      }
    }
    if(n%2!=0){
      System.out.println("Odd term: "+s1);
    }else{
      System.out.println("Even term: "+s2);
    }
    System.out.println("Sum of series = "+s);
    sc.close();
  }
}