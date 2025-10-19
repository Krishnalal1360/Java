import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Reverse_strings {
  public static void main(String[] args) {
    int l, m;
    char c;
    String st1="", st2="", st3="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    System.out.println("Length of original strings: "+st.length());
    st = st.concat(" ");
    System.out.println("Length of strings after adding whitespace: "+st.length());
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(Character.isWhitespace(c)==false){
        st1 = st1.concat(Character.toString(c));
      }
      if(Character.isWhitespace(c)==true){
        m = st1.length();
        m = m-1;
        for(int j=m;j>=0;j--){
          c = st1.charAt(j);
          st2 = st2.concat(Character.toString(c));
        }
        st2 = st2.concat(" ");
        st3 = st3.concat(st2);
        st1 = "";
        st2 = "";
      }
    }
    System.out.println("Length of reverse strings before trim: "+st3.length());
    st3 = st3.trim();
    System.out.println("Reverse strings: \n"+st3);
    System.out.println("length of reverse strings after trim: "+st3.length());;
    sc.close();
  }
}