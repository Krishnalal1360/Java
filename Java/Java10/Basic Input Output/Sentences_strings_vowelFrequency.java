import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Sentences_strings_vowelFrequency {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, vc=0;
    String st="", st1="";
    char c='\u0000', c1='\u0000';
    sc.nextLine();
    while(i <= n){
      System.out.println("\nEnter sentence "+i+" : ");
      if(sc.hasNextLine() == true){
        st = sc.nextLine();
        st = st.concat(" ");
        for(int j=0;j<st.length();j++){
          c = st.charAt(j);
          if(c != ' '){
            st1 = st1.concat(Character.toString(c));
          }else{
            for(int k=0;k<st1.length();k++){
              c1 = st1.charAt(k);
              if(c1=='A' || c1=='a' || c1=='E' || c1=='e' || c1=='I' || c1=='i' || c1=='O' || c1=='o' || c1=='U' || c1=='u'){
                vc = vc+1;
              }
            }
            System.out.println("\nWord: "+st1+", Frequency: "+vc);
            st1 = "";
            vc = 0;
          }
        }
      }
      i = i+1;
    }
    sc.close();
  }
}