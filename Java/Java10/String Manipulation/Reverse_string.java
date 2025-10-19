import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Reverse_string {
  public static void main(String[] args) {
    int l;
    char c;
    String st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    l = l-1;
    for(int i=l;i>=0;i--){
      c = st.charAt(i);
      st1 = st1.concat(Character.toString(c));
    }
    System.out.println("Reverse string: "+st1);
    sc.close();
  }
}