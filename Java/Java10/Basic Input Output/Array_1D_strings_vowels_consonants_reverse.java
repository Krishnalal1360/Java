import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Array_1D_strings_vowels_consonants_reverse {
  public static void main(String[] args) {

    int v=0, cs=0;
    char c='\u0000', c1='\u0000';
    String st="", st1="aeiouAEIOU", st2="";

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

    System.out.println("\nEnter strings/tokens: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.next();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    for(int i=0;i<ar.length;i++){
      st = ar[i];
      v = 0;
      for(int j=0;j<st.length();j++){
        c = st.charAt(j);
        for(int k=0;k<st1.length();k++){
          c1 = st1.charAt(k);
          if(c == c1){
            v = v+1;
          }
        }
      }
      cs = st.length() - v;
      System.out.println("\nString: "+st);
      System.out.println("Number of vowels: "+v);
      System.out.println("Number of consonants: "+cs);
      st2 = "";
      for(int k=st.length()-1;k>=0;k--){
        c = st.charAt(k);
        st2 = st2.concat(Character.toString(c));
      }
      System.out.println("Reverse: "+st2);
    }
    sc.close();
  }
}