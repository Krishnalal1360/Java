import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Palindrome_strings_from_strings {
  public static void main(String[] args) {
    int l, l1, d=0;
    char c, c1;
    String st1="", st2="", st3="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter string: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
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
        l1 = st1.length();
        l1 = l1-1;
        for(int j=l1;j>=0;j--){
          c1 = st1.charAt(j);
          st2 = st2.concat(Character.toString(c1));
        }
        if(st1.equalsIgnoreCase(st2)){
          st3 = st3.concat(st1);
          st3 = st3.concat(" ");
        }
        st1 = "";
        st2 = "";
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