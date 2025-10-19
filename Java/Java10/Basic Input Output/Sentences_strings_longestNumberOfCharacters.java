import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Sentences_strings_longestNumberOfCharacters {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, bsi=0, fsi=0;
    char c='\u0000';
    String st="", max="", st1="";
    sc.nextLine();
    while(i <= n){
      System.out.println("\nEnter sentence "+i+" : ");
      if(sc.hasNextLine() == true){
        st = sc.nextLine();
        st = st.toUpperCase();
        System.out.println("Sentence in UpperCase: \n"+st);
        fsi = st.indexOf('.');
        if(fsi > 0){
          st = st.replace('.', ' ');
        }else{
          st = st.concat(" ");
        }
        bsi = st.indexOf(' ');
        max = st.substring(0, bsi);
        for(int j=bsi+1;j<st.length();j++){
          c = st.charAt(j);
          if(c == ','){
            continue;
          }else if(c != ' '){
            st1 = st1.concat(Character.toString(c));
          }else{
            if(st1.length() > max.length()){
              max = st1;
            }else if(st1.length() == max.length()){
              if(st1.compareTo(max) > 0){
                max = st1;
              }
            }
            st1 = "";
          }
        }
        System.out.println("\nSentence is: \n"+st);
        System.out.println("Longest word is: "+max);
        System.out.println("Length of "+max+" is "+max.length());
      }
      i = i+1;
    }
    sc.close();
  }
}