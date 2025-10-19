import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Sentences_strings_deleteString {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, fsi=0, f=0;
    char c='\u0000';
    String st="", st1="", st2="";

    while(i <= n){

      System.out.println("\nEnter sentence "+i+": ");
      if(sc.hasNextLine() == true){

        sc.nextLine();
        st = sc.nextLine();
        fsi = st.indexOf('.');

        if(fsi > 0){
          st = st.replace('.', ' ');
        }else{
          st = st.concat(" ");
        }

        System.out.println("\nSentence is: \n"+st);
        st = st.toUpperCase();
        System.out.println("\nSentence in UpperCase: \n"+st);
        System.out.println("\nEnter string to delete: ");
        st1 = sc.next();
        st1 = st1.toUpperCase();
        System.out.println("\nString in UpperCase to delete: "+st1);

        for(int j=0;j<st.length();j++){
          c = st.charAt(j);
          if(c != ' '){
            st2 = st2.concat(Character.toString(c));
          }else{
            if(st1.equals(st2)){
              st2 = st2.concat(" ");
              st = st.replace(st2, "");
              f = 1;
            }
            st2 = "";
          }
        }

        if(f == 0){
          System.out.println("\nYou have entered string out of sentence!");
        }else{
          if(fsi > 0){
            st = st.trim();
            st = st.concat(".");
            System.out.println("\nNew Sentence is: \n"+st);
          }else{
            System.out.println("\nNew Sentence is: \n"+st);
          }
        }

      }
      i = i+1;
    }
    sc.close();
  }
}