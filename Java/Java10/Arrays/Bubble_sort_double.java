import java.util.Scanner;
public class Bubble_sort_double {
  public static void main(String[] args) {
    int n=0, l=0;
    double ar1[], temp=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size for double array: ");
    n = sc.nextInt();
    ar1 = new double[n];
    l = ar1.length;
    l = l-1;
    System.out.println("Enter elements: ");
    for(int i=0;i<=l;i++){
      ar1[i] = sc.nextDouble();
    }
    System.out.println("Elements are: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    for(int i=0;i<=l-1;i++){
      temp = ar1[i];
      for(int j=i+1;j<=l;j++){
        if(ar1[j] < ar1[i]){
          ar1[i] = ar1[j];
          ar1[j] = temp;
          temp = ar1[i];
        }
      }
    }
    System.out.println("Elements sorted in ascending order: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    for(int i=0;i<=l-1;i++){
      temp = ar1[i];
      for(int j=i+1;j<=l;j++){
        if(ar1[j] > ar1[i]){
          ar1[i] = ar1[j];
          ar1[j] = temp;
          temp = ar1[i];
        }
      }
    }
    System.out.println("Elements sorted in descending order: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    sc.close();
  }
}