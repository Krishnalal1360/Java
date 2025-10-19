import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Vowel_frequency_in_string_from_strings {
  public static void main(String[] args) {
    int l, l1, vc=0;
    char c;
    String st1 = "";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+st);
    st = st.concat(" ");
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        l1 = st1.length();
        l1 = l1-1;
        for(int j=0;j<=l1;j++){
          c = st1.charAt(j);
          if(c=='A' || c=='E' || c=='I' || c=='O' || c=='U'){
            vc = vc+1;
          }
        }
        System.out.println("Number of vowels present in "+st1+" = "+vc);
        st1 = "";
        vc = 0;
      }
    }
    sc.close();
  }
}