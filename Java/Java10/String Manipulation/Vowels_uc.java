import java.util.Scanner;
import java.lang.String;
public class Vowels_uc {
  public static void main(String[] args) {
    String st="AEIOU", s;
    int vc=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    s = sc.nextLine();
    System.out.println("Strings: \n"+s);
    s = s.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+s);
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