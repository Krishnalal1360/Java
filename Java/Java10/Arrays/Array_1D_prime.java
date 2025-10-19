import java.util.Scanner;
public class Array_1D_prime {
  public static void main(String[] args) {
    int e=0, f=0;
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

    System.out.println("\nPrime: ");
    for(int i=0;i<ar.length;i++){
      e = ar[i];
      if(e < 2){
        System.out.println("Element "+e+" is not prime");
      }else if(e == 2){
        System.out.println("Element "+e+" is prime");
      }else{
        f = 0;
        for(int j=2;j<e;j++){
          if(e%j == 0){
            System.out.println("Element "+e+" is not prime");
            f = 1;
            break;
          }
        }
        if(f == 0){
          System.out.println("Element "+e+" is prime");
        }
      }
    }
    sc.close();
  }
}