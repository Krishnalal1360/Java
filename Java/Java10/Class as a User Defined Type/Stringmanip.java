import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.lang.StringBuffer;
public class Stringmanip {

  private String st="", rev="";

  private void getStr(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter strings: ");
    st = sc.nextLine();
    st = st.concat(" ");
  }

  private void revStr(){
    int l = st.length()-1;
    char c='\u0000';
    String st1="";
    StringBuffer sb;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        st1 = st1.concat(Character.toString(c));
      }else{
        sb = new StringBuffer(st1);
        st1 = sb.reverse().toString();
        if(i == l){
          rev = rev.concat(st1);
        }else{
          rev = rev.concat(st1);
          rev = rev.concat(" ");
        }
        st1 = "";
      }
    }
  }

  private void display(){
    System.out.println("\nStrings: \n"+st);
    System.out.println("Reversed strings: \n"+rev);
  }

  public static void main(String[] args) {
    Stringmanip ob1 = new Stringmanip();
    ob1.getStr();
    ob1.revStr();
    ob1.display();
    
    Stringmanip ob2 = new Stringmanip();
    ob2.getStr();
    ob2.revStr();
    ob2.display();
  }
}