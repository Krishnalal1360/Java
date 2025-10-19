import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Strings_without_vowels {
  public static void main(String[] args) {
    int l, l1, count;
    char c, c1;
    String st1="aeiouAEIOU", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: "+st);
    l = st.length();
    l = l-1;
    l1 = st1.length();
    l1 = l1-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      count=0;
      for(int j=0;j<=l1;j++){
        c1 = st1.charAt(j);
        if(c==c1){
          count=1;
          break;
        }
      }
      if(count==0){
        st2 = st2.concat(Character.toString(c));
      }
    }
    System.out.println("Strings without vowels: "+st2);
    sc.close();
  }
}