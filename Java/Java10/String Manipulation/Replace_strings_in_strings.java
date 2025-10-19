import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Replace_strings_in_strings {
  public static void main(String[] args) {
    int cr=0;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    System.out.println("Enter number of corrections: ");
    cr = sc.nextInt();
    for(int i=1;i<=cr;i++){
      System.out.println("Enter string to replace: ");
      st1 = sc.next();
      System.out.println("Enter replaceable string: ");
      st2 = sc.next();
      st = st.replace(st1,st2);
    }
    System.out.println("New strings: \n"+st);
    sc.close();
  }
}