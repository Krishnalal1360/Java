import java.util.Scanner;
import java.lang.String;
public class Alphabetical_char_order {
  public static void main(String[] args) {
    int l, l1;
    char c, c1;
    String st1="ABCDEFGHIJKLMNOPQRSTUVWXYZ", st3="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    l1 = st1.length();
    l1 = l1-1;
    l = st.length();
    l = l-1;
    for(int i=0;i<=l1;i++){
      c1 = st1.charAt(i);
      for(int j=0;j<=l;j++){
        c = st.charAt(j);
        if(c1==c){
          st3 = st3.concat(Character.toString(c));
        }
      }
    }
    System.out.println("Alphabetical order string: "+st3);
    sc.close();
  }
}