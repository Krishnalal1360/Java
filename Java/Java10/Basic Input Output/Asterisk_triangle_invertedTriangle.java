import java.util.Scanner;
import java.lang.String;
public class Asterisk_triangle_invertedTriangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    
    System.out.println("\nEnter A for Asterisk Triangle");
    System.out.println("Enter B for Asterisk Inverted Triangle");
    System.out.println("Enter your choice: ");
    char c = sc.next().charAt(0);
    System.out.println();

    switch(c){
      case 'A':
      for(int i=0;i<n;i++){
        for(int j=0;j<=i;j++){
          System.out.print("* ");
        }
        System.out.println();
      }
      break;

      case 'B':
      for(int i=n-1;i>=0;i--){
        for(int j=0;j<=i;j++){
          System.out.print("* ");
        }
        System.out.println();
      }
      break;

      default:
      System.out.println("\nInvalid Choice!");
    }
    sc.close();
  }
}