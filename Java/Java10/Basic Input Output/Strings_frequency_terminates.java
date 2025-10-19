import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Strings_frequency_terminates {
  public static void main(String[] args) {
    int f=0;
    char c='\u0000';
    String st2=""; 

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter strings: ");
    String st = new String(sc.nextLine());

    st = st.concat(".");
    System.out.println("Strings: \n"+st);
    st = st.toLowerCase();
    System.out.println("Strings in LowerCase: \n"+st);

    System.out.println("\nEnter a string to calculate it's frequency: ");
    String st1 = sc.next();
    System.out.println("String: \n"+st1);

    st = st.replace("."," ");
    st = st.concat(" ");

    int l = st.length()-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c == '.'){
        break;
      }else if(c != ' '){
        st2 = st2.concat(Character.toString(c));
      }else{
        if(st2.equals(st1)){
          f = f+1;
        }
        st2 = "";
      }
    }
    System.out.println("\nFrequency of "+st1+" is "+f);
    sc.close();
  }
}