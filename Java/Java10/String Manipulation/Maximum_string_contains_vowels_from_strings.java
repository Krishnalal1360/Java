import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
//import java.lang.StringBuffer;
public class Maximum_string_contains_vowels_from_strings {
  public static void main(String[] args) {
    int l, l1, vc=0, vc1=0;
    char c, c1;
    String st1 = "AEIOU", st2="", st3=""; 
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+st);
    st = st.concat(" ");
    l = st.length();
    l = l-1;
    l1 = st1.length();
    l1 = l1-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        for(int j=0;j<=l1;j++){
          c1 = st1.charAt(j);
          if(c == c1){
            vc = vc+1;
          }
        }
        st2 = st2.concat(Character.toString(c));
      }else{
        if(vc > vc1){
          st3 = st2;
          vc1 = vc;
        }
        vc = 0;
        st2 = "";
      }
    }
    System.out.println("Maximum vowel contained in the string: "+st3);
    sc.close();
  }
}