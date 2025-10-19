import java.util.Scanner;
import java.lang.String;
import java.lang.Character;

public class Sentences_strings_firstChar {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, fsi=0;
    char c='\u0000';
    String st="", st1="", st2="";
    sc.nextLine();
    while(i <= n){
      System.out.println("\nEnter sentence "+i+": ");
      if(sc.hasNextLine() == true){
        st = sc.nextLine();
        st = st.toUpperCase();
        System.out.println("\nSentence in UpperCase: \n"+st);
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
            c = st1.charAt(0);
            st2 = st2.concat(Character.toString(c));
            st1 = "";
          }
        }
      }

      System.out.println("\nShort Form of Sentence is: "+st2);
      i = i+1;
    }
    sc.close();
  }
}
