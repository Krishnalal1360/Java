import java.util.Scanner;
import java.lang.String;
public class Pattern12 {
  public static void main(String[] args) {
    int ch=0, n=0;
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 1 for inverted asterisk triangle");
    System.out.println("Enter 2 for inverted alphabet triangle");
    System.out.println("Enter your choice: ");
    ch = sc.nextInt();
    switch(ch){
      case 1: 
              System.out.println("Enter number of rows: ");
              n = sc.nextInt();
              n = n-1;
              System.out.println("\nPattern: ");
              for(int i=n;i>=0;i--){
                for(int k=0;k<n-i;k++){
                  System.out.print(" ");
                }
                for(int j=0;j<=i;j++){
                  System.out.print("*");
                }
                System.out.println();
              }
              break;
      case 2:
              System.out.println("Enter a string: ");
              st = sc.next();
              st = st.toUpperCase();
              System.out.println("String in UpperCase: "+st);
              n = st.length();
              n = n-1;
              System.out.println("\nPattern: ");
              for(int i=n;i>=0;i--){
                for(int j=0;j<=i;j++){
                  System.out.print(st.charAt(j));
                }
                System.out.println();
              }
              break;
      default:
              System.out.println("Invalid choice");
    }
    sc.close();
  }
}