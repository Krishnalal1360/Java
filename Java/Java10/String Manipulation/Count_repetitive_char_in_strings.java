import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Count_repetitive_char_in_strings {
  public static void main(String[] args) {
    int l, count = 0;
    char c, c1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("String in UpperCase: \n"+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l-1;i++){
      c = st.charAt(i);
      c1 = st.charAt(i+1);
      if(c == c1){
        count = count+1;
      }
    }
    System.out.println("Number of repetitive characters in strings: \n"+count);
    sc.close();
  }
}