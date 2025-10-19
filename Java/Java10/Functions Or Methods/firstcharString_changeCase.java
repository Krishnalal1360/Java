import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class firstcharString_changeCase {

  static private void charCase(String st){
    char c='\u0000';
    String st1="";
    st = st.concat(" ");
    System.out.println("Strings: \n"+st);
    System.out.println("\nFirst character changed case: ");
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        c = st1.charAt(0);
        if(Character.isUpperCase(c) == true){
          c = Character.toLowerCase(c);
        }else if(Character.isLowerCase(c) == true){
          c = Character.toUpperCase(c);
        }
        System.out.println(c);
        st1 = "";
      }
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter strings: ");
    String st = sc.nextLine();
    charCase(st);
    sc.close();
  }
}