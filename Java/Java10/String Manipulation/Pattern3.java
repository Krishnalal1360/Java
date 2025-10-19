import java.util.Scanner;
import java.lang.String;
public class Pattern3 {
  public static void main(String[] args) {
    int l, c1;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    c1 = 0;
    System.out.println("Pattern: ");
    for(int i=(l-1);i>=0;i--){
      for(int j=c1;j<=(l-1);j++){
        c = st.charAt(j);
        System.out.print(c);
      }
      /*for(int k=0;k<(l-1)-i;k++){
        c = st.charAt(k);
        System.out.print(c);
      }*/
      for(int k=0;k<c1;k++){
        c = st.charAt(k);
        System.out.print(c);
      }
      System.out.println();
      c1 = c1+1;
    }
    sc.close();
  }
}