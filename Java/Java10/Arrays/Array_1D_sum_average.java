import java.util.Scanner;
public class Array_1D_sum_average {
  public static void main(String[] args) {
    int sum=0;
    float avg=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];

    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }

    System.out.println("\nArray is: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    for(int i=0;i<ar.length;i++){
      sum = sum+ar[i];
    }
    avg = (float)(sum*1.0/n);

    System.out.println("\nSum="+sum);
    System.out.println("Average="+avg);
    sc.close();
  }
}