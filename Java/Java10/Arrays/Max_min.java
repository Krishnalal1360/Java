import java.util.Scanner;
public class Max_min {
  public static void main(String[] args) {
    int max=0, min=0, l=0;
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
    l = ar.length;
    l = l-1;
    max = min = ar[0];
    for(int i=0;i<=l;i++){
      if(ar[i] > max){
        max = ar[i];
      }
      if(ar[i] < min){
        min = ar[i];
      }
    }
    System.out.println("Maximum element is: "+max);
    System.out.println("Minimum element is: "+min);
    sc.close();
  }
}