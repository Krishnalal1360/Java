import java.util.Scanner;
public class cubeNumber {

  static private int Cube(int n){
    int c=0;
    c = n*n*n;
    return c;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of numbers: ");
    int n = sc.nextInt();
    int num=0, r=0;
    for(int i=1;i<=n;i++){
      System.out.println("\nEnter number: ");
      num = sc.nextInt();
      r = Cube(num);
      System.out.println("Cube of "+num+" is "+r);
    }
    sc.close();
  }
}