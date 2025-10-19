import java.util.Scanner;
import java.lang.String;
public class Pattern1 {
  public static void main(String[] args) {
    int l;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    System.out.println("Pattern: ");
    for(int i=0;i<l;i++){
      for(int j=0;j<=i;j++){
        c = st.charAt(j);
        System.out.print(c);
      }
      System.out.println();
    }
    sc.close();
  }
}