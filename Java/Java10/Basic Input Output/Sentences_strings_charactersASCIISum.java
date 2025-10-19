import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Sentences_strings_charactersASCIISum {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, fsi=0, as=0;
    char c='\u0000', c1='\u0000';
    String st="", st1="";
    sc.nextLine();
    while(i <= n){
      System.out.println("\nEnter a sentence: ");
      if(sc.hasNextLine() == true){
        st = sc.nextLine();
        System.out.println("\nSentence is: \n"+st);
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
            System.out.println("Word is: "+st1);
            for(int k=0;k<st1.length();k++){
              c1 = st1.charAt(k);
              as = as+c1;
            }
            System.out.println("ASCII sum of "+st1+" is: "+as);
            st1 = "";
            as = 0;
          }
        }
      }
      i = i+1;
    }
    sc.close();
  }
}