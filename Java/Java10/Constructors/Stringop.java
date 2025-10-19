import java.util.Scanner;
import java.lang.String;
import java.lang.StringBuffer;

public class Stringop {

  private String st;

  private Stringop(){
    this.st = null;
  }

  private void encode(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    st = sc.next();
    st = st.toUpperCase();
    System.out.println("\nOriginal string: "+st);
    StringBuffer sb = new StringBuffer(st);
    char c='\u0000';
    for(int i=0;i<sb.length();i++){
      c = sb.charAt(i);
      if(c == 'Z'){
        c = 'A';
      }else{
        c = (char)(c+1);
      }
      sb.setCharAt(i, c);
    }
    st = sb.toString();
  }

  private void print(){
    System.out.println("\nCharacters of new string: ");
    for(int i=0;i<st.length();i++){
      System.out.println("st["+i+"]="+st.charAt(i));
    }
  }

  public static void main(String[] args) {
    Stringop ob1 = new Stringop();
    ob1.encode();
    ob1.print();
  }
}