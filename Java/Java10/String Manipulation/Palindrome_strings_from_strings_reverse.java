import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.lang.StringBuffer;
public class Palindrome_strings_from_strings_reverse {
  public static void main(String[] args) {
    int l, d=0;
    char c;
    String st1="", st2="", st3="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter string: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+st);
    System.out.println("Length: "+st.length());
    d = st.indexOf('.');
    if(d>0){
      st = st.replace('.',' ');
    }else{
      st = st.concat(" ");
    }
    System.out.println("New strings: \n"+st);
    System.out.println("Length: "+st.length());
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        StringBuffer sb = new StringBuffer(st1);
        st2 = sb.reverse().toString();
        if(st1.equals(st2)){
          st3 = st3.concat(st1);
          st3 = st3.concat(" ");
        }
        st1 = "";
      }
    }
    st1 = "";
    if(st3.length()>0){
      System.out.println("Palindrome words: ");
      for(int i=0;i<=(st3.length()-1);i++){
        c = st3.charAt(i);
        if(c != ' '){
          st1 = st1.concat(Character.toString(c));
        }else{
          System.out.println(st1);
          st1 = "";
        }
      }
    }else{
      System.out.println("No palindrome words!");
    }
    sc.close();
  }
}