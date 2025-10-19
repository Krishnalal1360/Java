import java.util.Scanner;
import java.lang.String;
public class Replace_vowels_with_asterisk_in_strings {
  public static void main(String[] args) {
    int l, l1;
    char c, c1;
    String st1="AEIOU";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("Strings: \n"+st);
    l = st.length();
    l = l-1;
    l1 = st1.length();
    l1 = l1-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c == ' '){
        continue;
      }
      for(int j=0;j<=l1;j++){
        c1 = st1.charAt(j);
        if(c==c1){
          st = st.replace(c,'*');
          break;
        }
      }
    }
    System.out.println("New strings: \n"+st);
    sc.close();
  }
}