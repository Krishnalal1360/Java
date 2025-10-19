import java.util.Scanner;
public class Divisible_sum {
  public static void main(String[] args) {
    int sum=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("Enter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("Elements are: ");
    for(int i=0;i<n;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    for(int i=0;i<ar.length;i++){
      if((ar[i]%3==0) || (ar[i]%5==0)){
        sum = sum+ar[i];
      }
    }
    System.out.println("Sum of elements divisible by 3 or 5 is: "+sum);
    sc.close();
  }
}