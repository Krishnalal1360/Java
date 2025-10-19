import java.util.Scanner;
import java.lang.String;
public class Pattern11 {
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
      for(int k=n-i;k>0;k--){
        System.out.print(' ');
      }
      for(int j=0;j<=i;j++){
        System.out.print(st.charAt(j));
      }
      System.out.println();
    }
    sc.close();
  }
}