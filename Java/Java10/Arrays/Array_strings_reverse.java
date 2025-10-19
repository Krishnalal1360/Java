import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.lang.StringBuffer;
public class Array_strings_reverse {
  public static void main(String[] args) {
    int bs=0;
    String st1="", st2="";

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);

    bs = st.indexOf('.');
    if(bs > 0){
      st = st.replace('.',' ');
      st = st.trim();
    }

    StringBuffer sb = new StringBuffer(st);
    st = sb.insert(0," ").toString();

    sb = new StringBuffer(st);
    st = sb.reverse().toString();

    char c [] = st.toCharArray();

    System.out.println("Characters in reverse order are: ");
    for(int i=0;i<c.length;i++){
      System.out.println("c["+i+"]="+c[i]);
    }

    for(int i=0;i<c.length;i++){
      if(c[i] != ' '){
        st1 = st1.concat(Character.toString(c[i]));
      }else{
        sb = new StringBuffer(st1);
        st1 = (sb.reverse()).toString();
        st2 = st2.concat(st1);
        st2 = st2.concat(" ");
        st1 = "";
      }
    }

    st2 = st2.trim();

    if(bs>0){
      sb = new StringBuffer(st2);
      st2 = sb.append(".").toString();
      c = st2.toCharArray();
    }else{
      c = st2.toCharArray();
    }

    System.out.println("Reverse array characters: ");
    for(int i=0;i<c.length;i++){
      System.out.println("c["+i+"]="+c[i]);
    }

    sc.close();
  }
}