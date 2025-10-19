import java.util.Scanner;
import java.lang.String;
public class ASCII_string {
  public static void main(String[] args) {
    int l;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      //System.out.println("ASCII of "+c+" = "+((int)(c)));
      System.out.println("ASCII of "+c+" = "+(c+0));
    }
    sc.close();
  }
}