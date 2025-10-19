import java.util.Scanner;
import java.lang.String;
public class Frequency_vowel_char_in_strings {
  public static void main(String[] args) {
    int l, l1, count;
    char c, c1;
    String st1 = "AEIOU";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    st = st.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+st);
    l1 = st1.length();
    l1 = l1-1;
    l = st.length();
    l = l-1;
    for(int i=0;i<=l1;i++){
      c1 = st1.charAt(i);
      count=0;
      for(int j=0;j<=l;j++){
        c = st.charAt(j);
        if(c1==c){
          count = count+1;
        }
      }
      System.out.println("Frequency of \'"+c1+"\' = "+count);
    }
    sc.close();
  }
}