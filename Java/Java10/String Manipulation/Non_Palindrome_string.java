import java.util.Scanner;
import java.lang.String;
import java.lang.StringBuffer;
public class Non_Palindrome_string {
  public static void main(String[] args) {
    int f=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    StringBuffer sb = new StringBuffer(st);
    sb = sb.reverse();
    if(st.equals(sb.toString())){
      f = 1;
    }
    if(f==0){
      st = st.concat(sb.toString());
      System.out.println( st+" is Non-Palindrome string!");
    }else{
      System.out.println("Enter Non Palindrome string!");
    }
    sc.close();
  }
}