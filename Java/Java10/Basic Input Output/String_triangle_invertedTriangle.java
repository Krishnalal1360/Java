import java.util.Scanner;
import java.lang.String;
public class String_triangle_invertedTriangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);

    System.out.println("\nEnter A for Token Triangle");
    System.out.println("Enter B for Token Inverted Triangle");
    System.out.println("Enter your choice: ");
    char c = sc.next().charAt(0);
    System.out.println();

    switch(c){
      case 'A':
      for(int i=0;i<st.length();i++){
        for(int j=0;j<=i;j++){
          c = st.charAt(j);
          System.out.print(c+" ");
        }
        System.out.println();
      }
      break;

      case 'B':
      for(int i=st.length()-1;i>=0;i--){
        for(int j=0;j<=i;j++){
          c = st.charAt(j);
          System.out.print(c+" ");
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