import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Char_in_String {
  public static void main(String[] args) {
    int l, uc=0, lc=0, d=0, s=0;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if(Character.isLetter(c)==true){
        if(Character.isUpperCase(c)){
          uc = uc+1;
        }else{
          lc = lc+1;
        }
      }else if(Character.isDigit(c)==true){
        d = d+1;
      }else{
        s = s+1;
      }
    }
    System.out.println("Number of Uppercase letters: "+uc);
    System.out.println("Number of Lowercase letters: "+lc);
    System.out.println("Number of Digits: "+d);
    System.out.println("Number of Special characters: "+s);
    sc.close();
  }
}