import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Sentences_strings_beginCapslock_endSmall {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter number of sentences: ");
    int n = sc.nextInt();

    int i=1, f=0, fsi=0;
    char c='\u0000', c1='\u0000', c2='\u0000';
    String st="", st1="";
    sc.nextLine();

    while(i <= n){

      System.out.println();
      System.out.println("\nEnter sentence "+i+": ");

      if(sc.hasNextLine() == true){

        st = sc.nextLine();
        fsi = st.indexOf('.');
        if(fsi > 0){
          st = st.replace('.', ' ');
        }else{
          st = st.concat(".");
        }

        System.out.println("\nStrings which begins with CapsLock and ends with Small: ");
        for(int j=0;j<st.length();j++){
          c = st.charAt(j);
          if(c != ' '){
            st1 = st1.concat(Character.toString(c));
          }else{
            c1 = st1.charAt(0);
            c2 = st1.charAt(st1.length()-1);
            if((Character.isUpperCase(c1) == true) && (Character.isLowerCase(c2) == true)){
              if(j == st.length()-1){
                System.out.print(st1);
              }else{
                System.out.print(st1+" ");
              }
              f = 1;
            }
            st1 = "";
          }
        }
      }
      i = i+1;
    }

    if(f == 0){
      System.out.println("\nNo string found!");
    }

    sc.close();
  }
}