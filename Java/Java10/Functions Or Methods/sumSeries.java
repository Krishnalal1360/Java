import java.util.Scanner;
public class sumSeries {

  static private int sum(int n){
    int sum=0;
    for(int i=1;i<=n;i++){
      sum = sum+(i*(i+1));
    }
    return sum;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of terms: ");
    int n = sc.nextInt();
    int sum = sum(n);
    System.out.println("Sum of first "+n+" terms of series is: "+sum);
    sc.close();
  }
}