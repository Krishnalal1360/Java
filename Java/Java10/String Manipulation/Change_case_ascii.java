import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Change_case_ascii {
  public static void main(String[] args) {
    String st1="";
    int l, j;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      j = (int)(c);
      if(j>=65 && j<=90){
        j = j+32;
        c = (char)(j);
        st1 = st1.concat(Character.toString(c));
      }else if(j>=97 && j<=122){
        j = j-32;
        c = (char)(j);
        st1 = st1.concat(Character.toString(c));
      }else{
        st1 = st1.concat(Character.toString(c));
      }
    }
    System.out.println("New Strings after converting each character case: \n"+st1);
    sc.close();
  }
}