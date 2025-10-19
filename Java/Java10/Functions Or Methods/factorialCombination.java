import java.util.Scanner;
public class factorialCombination {

  static private int Factorial(int n){
    int f=1;
    for(int i=2;i<=n;i++){
      f = f*i;
    }
    return f;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nCombination");
    System.out.println("Enter total items: ");
    int n = sc.nextInt();
    System.out.println("Enter selected items: ");
    int r = sc.nextInt();
    int c = Factorial(n)/(Factorial(r)*Factorial(n-r));
    System.out.println("\nCombination result: "+c);
    sc.close();
  }
}