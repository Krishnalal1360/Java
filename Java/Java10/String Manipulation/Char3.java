import java.util.Scanner;
import java.lang.String;
public class Char3 {
  public static void main(String[] args) {
    String st;
    int l;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    st = sc.next();
    System.out.println("String: "+st);
    System.out.println("Pattern: ");
    /*for(String i: st){
      System.out.println(i);
    }*/
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      System.out.println(c);
    }
    sc.close();
  }
}