import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Char_replace_vowel_in_string {
  public static void main(String[] args) {
    int l;
    char c ;
    String st1 = "";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    st = st.toLowerCase();
    System.out.println("String in LowerCase: "+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
        c = (char)((int)(c)+1);
        st1 = st1.concat(Character.toString(c));
      }else{
        st1 = st1.concat(Character.toString(c));
      }
    }
    System.out.println("New string: "+st1);
    sc.close();
  }
}