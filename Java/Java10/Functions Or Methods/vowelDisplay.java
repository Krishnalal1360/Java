import java.util.Scanner;
public class vowelDisplay {

  static private void displayVowel(String st){
    int f=0;
    char c='\u0000', c1='\u0000';
    String st1="aeiouAEIOU";
    System.out.println("\nVowel/s: ");
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      for(int j=0;j<st1.length();j++){
        c1 = st1.charAt(j);
        if(c == c1){
          f = 1;
          System.out.println(c);
        }
      }
    }
    if(f == 0){
      System.out.println("No vowel found!");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = new String(sc.next());
    System.out.println("\nString: "+st);
    displayVowel(st);
    sc.close();
  }
}