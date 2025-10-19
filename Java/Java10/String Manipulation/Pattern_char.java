import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Pattern_char {
  public static void main(String[] args) {
    int l, l1;
    char c;
    String st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: \n"+st);
    System.out.println("Length before adding space: "+st.length());
    st = st.concat(" ");
    System.out.println("Length after adding space: "+st.length());
    l = st.length();
    l = l-1;
    System.out.println("Enter F to print first characters");
    System.out.println("Enter L to print last characters");
    System.out.println("Enter your choice: ");
    c = sc.next().charAt(0);
    System.out.println("Pattern: ");
    switch(c){
      case 'F':
                for(int i=0;i<=l;i++){
                  c = st.charAt(i);
                  if(Character.isWhitespace(c)==false){
                    st1 = st1.concat(Character.toString(c));
                  }else{
                    System.out.print(st1.charAt(0));
                    System.out.println();
                    st1 = "";
                  }
                }
                break;
      case 'L':
                for(int i=0;i<=l;i++){
                  c = st.charAt(i);
                  if(Character.isWhitespace(c)==false){
                    st1 = st1.concat(Character.toString(c));
                  }else{
                    l1 = st1.length();
                    l1 = l1-1;
                    if(st1.charAt(l1)!='.'){
                      System.out.print(st1.charAt(l1));
                    }else{
                      l1 = l1-1;
                      System.out.print(st1.charAt(l1));
                    }
                    System.out.println();
                    st1 = "";
                  }
                }
                break;
      default:
                System.out.println("Invalid choice");
    }
    sc.close();
  }
}