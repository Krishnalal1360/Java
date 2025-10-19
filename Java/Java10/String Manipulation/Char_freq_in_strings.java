import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Char_freq_in_strings {
  public static void main(String[] args) {
    int l, f=0;
    char c1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+st);
    System.out.println("Enter a character to search: ");
    char c = sc.next().charAt(0);
    System.out.println("Character: "+c);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c1 = st.charAt(i);
      if(c==c1){
        f = f+1;
      }
    }
    System.out.println("Frequency of character "+c+" is: "+f);
    sc.close();
  }
}