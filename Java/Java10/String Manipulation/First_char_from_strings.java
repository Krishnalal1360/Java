import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class First_char_from_strings {
  public static void main(String[] args) {
    int l;
    char c;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    st = st.concat(" ");
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        st2 = st2.concat(Character.toString(st1.charAt(0)));
        st1 = "";
      }
    }
    System.out.println("Short form: "+st2);
    sc.close();
  }
}