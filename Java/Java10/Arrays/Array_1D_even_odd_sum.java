import java.util.Scanner;
public class Array_1D_even_odd_sum {
  public static void main(String[] args) {
    int es=0, os=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n+2];

    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length-2;i++){
      ar[i] = sc.nextInt();
    }

    System.out.println("\nArray is: ");
    for(int i=0;i<ar.length-2;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    for(int i=0;i<ar.length-2;i++){
      if(ar[i]%2==0){
        es = es+ar[i];
      }else{
        os = os+ar[i];
      }
    }

    ar[(ar.length-1)-1] = es;
    ar[(ar.length-1)-0] = os;

    System.out.println("\nEven sum = "+ar[(ar.length-1)-1]);
    System.out.println("Odd sum = "+ar[(ar.length-1)]);

    System.out.println("\nArray is: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    sc.close();
  }
}