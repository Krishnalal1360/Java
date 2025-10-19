import java.util.Scanner;
import java.lang.String;
public class Vowels_lc {
  public static void main(String[] args) {
    String st="aeiou", s;
    int vc=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    s = sc.nextLine();
    System.out.println("Strings: \n"+s);
    s = s.toLowerCase();
    System.out.println("Strings in LowerCase: \n"+s);
    for(int i=0;i<s.length();i++){
      for(int j=0;j<st.length();j++){
        if(s.charAt(i)==st.charAt(j)){
          vc = vc+1;
        }
      }
    }
    System.out.println("No. of vowels: "+vc);
    sc.close();
  }
}