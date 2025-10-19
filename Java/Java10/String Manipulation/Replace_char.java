import java.util.Scanner;
import java.lang.String;
public class Replace_char {
  public static void main(String[] args) {
    int l;
    char c, c1, c2;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    st = st.toLowerCase();
    System.out.println("Strings in LowerCase: \n"+st);
    System.out.println("Enter a character from strings to replace: ");
    c = sc.next().charAt(0);
    System.out.println("Enter a replaceable character: ");
    c1 = sc.next().charAt(0);
    l = st.length();
    for(int i=0;i<l;i++){
      c2 = st.charAt(i);
      if(c2==c){
        st = st.replace(c,c1);
      }
    }
    System.out.println("New Strings: \n"+st);
    sc.close();
  }
}