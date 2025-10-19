import java.util.Scanner;
public class Series32 {
  public static void main(String[] args) {
    int n=0;
    float s=0.0f, s1=0.0f, s2=0.0f, c=1.0f, c1=2.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      if(i%2!=0){
        s1=((float)(c/(c+1)));
        s=s+s1;
        c=c+c1;
      }else{
        s2=((float)(c/(c+1)));
        s=s+s2;
        c=c+c1;
      }
    }
    if(n%2!=0){
      System.out.println("Odd term: "+s1);
    }else{
      System.out.println("Even term: "+s2);
    }
    System.out.println("Sum of the series: "+s);
    sc.close();
  }
}
