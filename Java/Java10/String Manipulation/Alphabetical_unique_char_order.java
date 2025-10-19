import java.util.Scanner;
import java.lang.String;
public class Alphabetical_unique_char_order {
  public static void main(String[] args) {
    int l;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a unique string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    l = st.length();
    l = l-1;
    for(char i='A';i<='Z';i++){
      for(int j=0;j<=l;j++){
        c = st.charAt(j);
        if((i==c)||(i==(char)(c-32))){
          System.out.print(c);
          break;
        }
      }
    }
    sc.close();
  }
}