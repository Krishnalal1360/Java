import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class String_freq_in_Strings {
  public static void main(String[] args) {
    int l, f=0, d=0;
    char c;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    System.out.println("Length of strings before adding space: "+st.length());
    d = st.lastIndexOf('.');
    System.out.println("Index of dot: "+d);
    if(d!=1){
      st = st.replace('.','\u0032');
      System.out.println("Strings after removing full stop: \n"+st);
      System.out.println("Length of strings after adding space: "+st.length());
    }else{
      st = st.concat(" ");
      System.out.println("Length of strings after adding space: "+st.length());
    }
    System.out.println("Enter a string to search: ");
    st1 = sc.nextLine();
    System.out.println("Search string: "+st1);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(Character.isWhitespace(c)==false){
        st2 = st2.concat(Character.toString(c));
      }
      if(Character.isWhitespace(c)==true){
        if(st1.equals(st2)==true){
          f = f+1;
        }
        st2 = "";
      }
    }
    System.out.println("Frequency of search string: "+f);
    sc.close();
  }
}