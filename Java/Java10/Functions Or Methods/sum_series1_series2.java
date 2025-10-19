import java.util.Scanner;
public class sum_series1_series2 {

  static private void Sum(int n){
    float sum=0.0f;
    System.out.println("\nNumber of terms: "+n);
    for(int i=1;i<=n;i++){
      sum = sum+((float)(1.0/i));
    }
    System.out.println("Sum of "+n+" terms: "+sum);
  }

  static private void Sum(int a, int n){
    float sum=0.0f;
    System.out.println("\nNumber of terms: "+n);
    System.out.println("Value of a: "+a);
    int c1=1;
    for(int i=1;i<=n;i++){
      sum = sum+((float)(c1/Math.pow(a, c1+1)));
      c1 = c1+3;
    }
    System.out.println("Sum of "+n+" terms: "+sum);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nSeries1");
    System.out.println("Enter number of terms: ");
    int n = sc.nextInt();
    Sum(n);
    System.out.println("\nSeries2");
    System.out.println("Enter number of terms: ");
    n = sc.nextInt();
    System.out.println("Enter value for a:");
    int a = sc.nextInt();
    Sum(a, n);
    sc.close();
  }
}