import java.util.Scanner;
public class Pattern11 {
  public static void main(String[] args) {
    int ch=0, n=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 1 for Triangle Pattern");
    System.out.println("Enter 2 for Inverted Triangle Pattern");
    System.out.println("Enter your choice: ");
    ch = sc.nextInt();
    switch(ch){
      case 1: 
              System.out.println("Enter number of rows: ");
              n = sc.nextInt();
              System.out.println("Pattern: ");
              for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                  System.out.print(i+" ");
                }
                System.out.println();
              }
              break;
      case 2: 
              System.out.println("Enter number of rows: ");
              n = sc.nextInt();
              System.out.println("Pattern: ");
              for(int i=n;i>=1;i--){
                for(int j=1;j<=i;j++){
                  System.out.print(i+" ");
                }
                System.out.println();
              }
              break;
      default:
              System.out.println("Invalid Choice");
    }
    sc.close();
  }
}
