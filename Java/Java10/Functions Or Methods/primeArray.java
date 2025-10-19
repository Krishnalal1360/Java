import java.util.Scanner;
public class primeArray {

  static private int Prime(int n){
    int f=0;
    if(n < 2){
      return 0;
    }
    for(int i=2;i<=n/2;i++){
      if(n%i == 0){
        f = 1;
        break;
      }
    }
    if(f == 0){
      return 1;
    }else{
      return 0;
    }
  }

  public static void main(String[] args) {
    int r=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("\nEnter elements");
    for(int i=0;i<ar.length;i++){
      System.out.println("Enter element at index "+i+": ");
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    System.out.println("\nChecking Prime: ");
    for(int i=0;i<ar.length;i++){
      r = Prime(ar[i]);
      if(r == 1){
        System.out.println(ar[i]+" is Prime");
      }else{
        System.out.println(ar[i]+" is not Prime");
      }
    }
    sc.close();
  }
}