import java.util.Scanner;
import java.lang.String;
public class First_Char_UpperCase {
  public static void main(String[] args) {
    int l;
    char c;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings in LowerCase: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    st = st.toLowerCase();
    System.out.println("LowerCase strings: \n"+st);
    System.out.println("Length of LowerCase strings: \n"+st.length());
    st = st.concat(" ");
    System.out.println("Length after adding space: "+st.length());
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c!=' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        st1 = st1.replace((st1.charAt(0)),(Character.toUpperCase(st1.charAt(0))));
        st2 = st2.concat(st1);
        if(i!=l){
          st2 = st2.concat(" ");
        }else{
          st2 = st2.concat("");
        }
        st1 = "";
      }
    }
    System.out.println("New strings: \n"+st2);
    System.out.println("Length: "+st2.length());
    //st2 = st2.trim();
    //System.out.println("Length after trim: "+st2.length());
    sc.close();
  }
}