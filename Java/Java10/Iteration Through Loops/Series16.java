import java.util.Scanner;
public class Series16 {
  public static void main(String[] args) {
    int n=0; 
    double s=0.0d, c=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
      c=(i*(i+1));
      s=s+c;
    }
    System.out.println("n="+n+"th term: "+c);
    System.out.println("Sum of series = "+s);
    sc.close();
  }
}