import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Maximum_char_in_strings {
  public static void main(String[] args) {
    int l, l1, cc=0, mc=0;
    char c, c1, cm = '\u0000';
    String st1 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    l1 = st1.length();
    l1 = l1-1;
    l = st.length();
    l = l-1;
    for(int i=0;i<=l1;i++){
      c1 = st1.charAt(i);
      cc = 0;
      for(int j=0;j<=l;j++){
        c = st.charAt(j);
        if(c1 == c){
          cc = cc+1;
        }
      }
      if(cc>mc){
        mc = cc;
        cm = c1;
      }
    }
    System.out.println("Maximum character "+cm+" occurred "+mc+" times!");
    sc.close();
  }
}