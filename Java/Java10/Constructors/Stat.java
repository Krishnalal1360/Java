import java.util.Scanner;

public class Stat {

  private int n, ar[];
  double m=0.0d, sd=0.0d;

  private Stat(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    n = sc.nextInt();
    ar = new int[n];
    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  private double mean(){
    int sum=0;
    for(int i=0;i<ar.length;i++){
      sum = sum+ar[i];
    }
    m = sum/ar.length;
    return m;
  }

  private void dev(){
    System.out.println("\nStandard deviation of each element: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+(m-ar[i]));
    }
  }

  public static void main(String[] args) {
    Stat ob1 = new Stat();
    double r = ob1.mean();
    System.out.println("\nMean="+r);
    ob1.dev();
  }
}