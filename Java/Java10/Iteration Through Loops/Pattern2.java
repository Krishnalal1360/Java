import java.util.Scanner;
public class Pattern2 {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Pattern: ");
    for(int i=n;i>=1;i=i-2){
      for(int j=1;j<=i;j++){
        System.out.print(j+" ");
      }
      System.out.println();
    }
    sc.close();
  }
}