import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Blankspaces_Words_Characters {
  public static void main(String[] args) {
    int l, bs=0, ws=0, cs=0;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if(Character.isWhitespace(c)==true){
        bs = bs+1;
      }else{
        cs = cs+1;
      }
    }
    ws = bs+1;
    System.out.println("Number of blank spaces: "+bs);
    System.out.println("Number of characters: "+cs);
    System.out.println("Number of words: "+ws);
    sc.close();
  }
}