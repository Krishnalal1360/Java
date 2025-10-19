import java.util.Scanner;
import java.lang.String;
public class Longest_string_in_strings {
  public static void main(String[] args) {
    int l, ws=0;
    char c;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    st = st.concat(" ");
    System.out.println("Strings: \n"+st);
    l = st.length();
    l = l-1;
    ws = st.indexOf(" ");
    st1 = st.substring(0,ws);
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        st2 = st2.concat(Character.toString(c));
      }else{
        if(st2.length() > st1.length()){
          st1 = st2;
        }
        st2 = "";
      }
    }
    System.out.println("Longest string: "+st1);
    System.out.println("Length: "+st1.length());
    sc.close();
  }
}