import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.lang.StringBuffer;
public class Sentences_stringsPalindrome {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, fsi=0;
    char c='\u0000';
    String st="", st1="", st2="";
    StringBuffer sb = new StringBuffer();
    sc.nextLine();
    while(i <= n){
      System.out.println("\nEnter sentence "+i+": ");
      if(sc.hasNextLine() == true){
        st = sc.nextLine();
        System.out.println("Sentence: \n"+st);
        st = st.toUpperCase();
        System.out.println("Sentence in UpperCase: \n"+st);
        fsi = st.indexOf('.');
        if(fsi > 0){
          st = st.replace('.', ' ');
        }else{
          st = st.concat(" ");
        }
        for(int j=0;j<st.length();j++){
          c = st.charAt(j);
          if(c != ' '){
            st1 = st1.concat(Character.toString(c));
          }else{
            sb = new StringBuffer(st1);
            st2 = sb.reverse().toString();
            if(st1.equals(st2)){
              System.out.println(st1+" is Palindrome");
            }
            st1 = "";
          }
        }
      }
      i = i+1;
    }
    sc.close();
  }
}