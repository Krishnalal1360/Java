import java.util.Scanner;
public class Prime1 {
  public static void main(String[] args) {
    int a, k, pc=0, n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n for total number of prime numbers: ");
    n = sc.nextInt();
    System.out.println("Enter first number: ");
    a = sc.nextInt();
    System.out.println("Prime numbers are: ");
    while(pc<n){
      k=0;
      if(a==0||a==1){
        System.out.println("Don't enter 0 or 1 as first number!");
        break;
      }
      for(int i=2;i<=a/2;i++){
        if(a%i==0){
          k=k+1;
        }
      }
      if(k==0){
        System.out.print(a+" ");
        pc=pc+1;
      }
      a=a+1;
    }
    sc.close();
  }
}