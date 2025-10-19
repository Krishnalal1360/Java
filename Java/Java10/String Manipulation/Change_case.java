import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Change_case {
  public static void main(String[] args) {
    String st1="";
    int l;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if(Character.isUpperCase(c)==true){
        c = Character.toLowerCase(c);
        st1 = st1.concat(Character.toString(c));
      }else{
        c = Character.toUpperCase(c);
        st1 = st1.concat(Character.toString(c));
      }
    }
    System.out.println("New Strings after converting each character case: \n"+st1);
    sc.close();
  }
}