import java.util.Scanner;
import java.lang.String;
public class Pattern2 {
  public static void main(String[] args) {
    int l;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    System.out.println("Pattern: ");
    for(int i=l-1;i>=0;i--){
      for(int k=0;k<((l-1)-i);k++){
        System.out.print(" ");
      }
      for(int j=0;j<=i;j++){
        c = st.charAt(j);
        System.out.print(c);
      }
      System.out.println();
    }
    sc.close();
  }
}