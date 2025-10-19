import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.lang.StringBuffer;
public class Strings_reverse {
  public static void main(String[] args) {
    int l, d=0;
    char c;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    StringBuffer sb = new StringBuffer(st);
    //sb.insert(0,' ');
    //st = sb.toString();
    System.out.println("Length before space insert: "+st.length());
    st = (sb.insert(0,' ')).toString();
    System.out.println("Strings: \n"+st);
    System.out.println("Length after space insert: "+st.length());
    l = st.length();
    l = l-1;
    for(int i=l;i>=0;i--){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        sb = new StringBuffer(st1);
        //sb = sb.reverse();
        st1 = (sb.reverse()).toString();
        st2 = st2.concat(st1);
        st2 = st2.concat(" ");
        st1 = "";
      }
    }
    st2 = st2.trim();
    d = st2.indexOf(".");
    if(d>0){
      st2  = st2.substring(0,d)+st2.substring(d+1,st2.length());
      st2 = st2.concat(".");
    }
    System.out.println("Reverse strings: \n"+st2);
    sc.close();
  }
}