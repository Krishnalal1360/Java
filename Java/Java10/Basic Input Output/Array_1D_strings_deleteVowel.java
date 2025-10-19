import java.util.Scanner;
import java.lang.String;
public class Array_1D_strings_deleteVowel {
  public static void main(String[] args) {

    char c='\u0000', c1='\u0000';
    String st="", st1="aeiouAEIOU";

    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

    System.out.println("\nEnter strings: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.next();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    System.out.println("\nVowel Deleted Strings: ");
    for(int i=0;i<ar.length;i++){
      st = ar[i];
      for(int j=0;j<st.length();j++){
        c = st.charAt(j);
        for(int k=0;k<st1.length();k++){
          c1 = st1.charAt(k);
          if(c == c1){
            st = st.replace(c,'\u0000');
          }
        }
      }
      ar[i] = st;
      System.out.println("ar["+i+"]="+ar[i]);
    }
    sc.close();
  }
}