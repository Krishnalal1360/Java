import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class firstchar_Strings {

  static private void firstChar(String st){
    char c='\u0000';
    String st1="";
    st = st.concat(" ");
    System.out.println("\nStrings: "+st);
    System.out.println("\nFirst Characters: ");
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        c = st1.charAt(0);
        System.out.println(c);
        st1 = "";
      }
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter strings: ");
    String st = sc.nextLine();
    firstChar(st);
    sc.close();
  }
}