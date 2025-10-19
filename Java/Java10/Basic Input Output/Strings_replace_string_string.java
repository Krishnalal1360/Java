import java.util.Scanner;
import java.lang.String;

public class Strings_replace_string_string {
  public static void main(String[] args) {

    String st="", st1="", st2="", st3="";

    //String st1="", st2="";

    Scanner sc = new Scanner(System.in);

    /*System.out.println("\nEnter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    st = st.toUpperCase();
    System.out.println("Strings in UpperCase: \n"+st);

    System.out.println("\nEnter string to replace: ");
    st1 = sc.next();
    st1 = st1.toUpperCase();
    
    System.out.println("\nEnter replaceable string: ");
    st2 = sc.next();
    st2 = st2.toUpperCase();

    st = st.replace(st1,st2);
    
    System.out.println("\nNew Strings: \n"+st);*/

    System.out.println("\nEnter string to replace: ");
    st1 = sc.next();
    System.out.println("Enter replaceable string: ");
    st3 = sc.next();
    while(true){
      System.out.println("Enter a string/full stop to terminate: ");
      st = sc.next();
      if(st.equals(".")){
        break;
      }else if(st.equalsIgnoreCase(st1)){
        st2 = st2.concat(st3);
        st2 = st2+" ";
      }else{
        st2 = st2.concat(st);
        st2 = st2+" ";
      }
    }

    System.out.println("\nNew Strings: \n"+st2);
    sc.close();
  }
}