import java.util.Scanner;
import java.lang.String;
public class Pattern8 {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    n = st.length();
    n = n-1;
    System.out.println("\nPattern: ");
    for(int i=0;i<=n;i++){
      for(int j=0;j<=n-i;j++){
        System.out.print(st.charAt(j));
      }
      for(int k=0;k<i;k++){
        System.out.print(st.charAt(k));
      }
      System.out.println();
    }
    sc.close();
  }
}