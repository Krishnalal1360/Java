import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Delete_repetitive_char_in_string {
  public static void main(String[] args) {
    int l;
    char c, c1;
    String st1 = "";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    st = st.toLowerCase();
    System.out.println("String in LowerCase: \n"+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l-1;i++){
      c = st.charAt(i);
      c1 = st.charAt(i+1);
      if(c == c1){
        continue;
      }else{
        st1 = st1.concat(Character.toString(c));
      }
    }
    st1 = st1.concat(Character.toString(st.charAt(st.length()-1)));
    System.out.println("New string after deleting repetitive character: \n"+st1);
    sc.close();
  }
}