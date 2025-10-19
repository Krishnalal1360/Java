import java.util.Scanner;
import java.lang.String;
public class Strings_terminates_fullStop {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter strings: ");
    String st = new String(sc.nextLine());

    char c[] = st.toCharArray();

    System.out.println("\nTokens: ");
    /*for(int i=0;i<c.length;i++){
      if(c[i] != ' '){
        System.out.print(c[i]);
      }else{
        System.out.println();
      }
    }
    System.out.println();
    System.out.println();*/
    for(char i: c){
      if(i == '.'){
        break;
      }else if(i != ' '){
        System.out.print(i);
      }else{
        System.out.println();
      }
    }
    sc.close();
  }
}