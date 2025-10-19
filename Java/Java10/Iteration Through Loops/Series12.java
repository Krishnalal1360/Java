import java.util.Scanner;
public class Series12 {
  public static void main(String[] args) {
    int n=0;
    double s1, s2, s=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      s1=0;
      s2=1;
      for(int j=1;j<=(i+1);j++){
        s1=s1+j;
        s2=s2*j;
      }
      s=s+(s1/s2);
    }
    System.out.println("Sum="+s);
    sc.close();
  }
}