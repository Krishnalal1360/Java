import java.util.Scanner;
public class Numbers_sum {
  public static void main(String[] args) {
    int sum=0, num=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of numbers: ");
    int n = sc.nextInt();

    System.out.println("\nEnter numbers: ");
    for(int i=1;i<=n;i++){
      System.out.println("Enter number: ");
      num = sc.nextInt();
      sum = sum+num;
    }

    System.out.println("\nSum of "+n+" numbers is "+sum);
    sc.close();
  }
}