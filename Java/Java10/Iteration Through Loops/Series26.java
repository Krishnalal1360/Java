import java.util.Scanner;
public class Series26 {
  public static void main(String[] args) {
    int a, n;
    float s1=0.0f, s2=0.0f, s3=0.0f, s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a and n value: ");
    a = sc.nextInt();
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s1=1.0f;
      for(int j=1;j<=(i+1);j++){
        s1=s1*j;
      }
      if(i%2!=0){
        s2=((float)(a/s1));
        s=s+s2;
      }else{
        s3=-((float)(a/s1));
        s=s+s3;
      }
    }
    if(n%2!=0){
      System.out.println("Odd term: "+s2);
    }else{
      System.out.println("Even term: "+s3);
    }
    System.out.println("Sum of series: "+s);
    sc.close();
  }
}
