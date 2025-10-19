import java.util.Scanner;
import java.lang.String;
public class Strings_delete_middleName {
  public static void main(String[] args) {
    int bsi=0;
    String st1="";

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter First, Middle and Last Name: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);

    bsi = st.indexOf(' ');
    st1 = st.substring(0, bsi);

    bsi = st.lastIndexOf(' ');
    st1 = st1.concat(st.substring(bsi));

    System.out.println("\nFirst and Last Name: \n"+st1);
    sc.close();
  }
}