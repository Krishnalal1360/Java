import java.util.Scanner;
//import java.lang.Character;
import java.lang.String;
public class Count_vowels_consonants {
  public static void main(String[] args) {
    int l, l1, count=0, count1=0;
    char c, c1;
    String st1="aeiouAEIOU";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: "+st);
    l = st.length();
    l1 = st1.length();
    l1 = l1-1;
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if(c==' '){
        count1 = count1+1;
      }
      for(int j=0;j<=l1;j++){
        c1 = st1.charAt(j);
        if(c==c1){
          count = count+1;
          break;
        }
      }
    }
    System.out.println("Total number of characters: "+l);
    System.out.println("Number of vowels: "+count);
    System.out.println("Number of whitespaces: "+count1);
    System.out.println("Number of consonants: "+(l-count-count1));
    sc.close();
  }
}