import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class display_stringInt_stringChar {

  static private void Display(String st, int d){
    System.out.println("\nString: "+st);
    System.out.println("Digit: "+d);
    char c='\u0000';
    if(d == 1){
      System.out.println("\nUpperCase Characters: ");
      for(int i=0;i<st.length();i++){
        c = st.charAt(i);
        if(Character.isUpperCase(c) == true){
          System.out.println(c);
        }
      }
    }else{
      System.out.println("\nLowerCase Characters: ");
      for(int i=0;i<st.length();i++){
        c = st.charAt(i);
        if(Character.isLowerCase(c) == true){
          System.out.println(c);
        }
      }
    }
  }

  static private void Display(String st, char c){
    System.out.println("\nString: "+st);
    System.out.println("Character: "+c);
    String st1="aeiouAEIOU";
    char c1='\u0000';
    if(c == 'v'){
      System.out.println("\nVowels: ");
      for(int i=0;i<st.length();i++){
        c = st.charAt(i);
        for(int j=0;j<st1.length();j++){
          c1 = st1.charAt(j);
          if(c == c1){
            System.out.println(c);
          }
        }
      }
    }else{
      System.out.println("\nConsonants: ");
      for(int i=0;i<st.length();i++){
        c = st.charAt(i);
        if((c != 'A') && (c != 'a') && (c != 'E') && (c != 'e') && (c != 'I') && (c != 'i') && (c != 'O') && (c != 'o') && (c != 'U') && (c != 'u')){
          System.out.println(c);
        }
      }
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = sc.next();
    System.out.println("Enter 1 to display all UpperCase characters");
    System.out.println("Enter 0 to display all LowerCase characters");
    int d = sc.nextInt();
    Display(st, d);
    System.out.println("\nEnter a string: ");
    st = sc.next();
    System.out.println("Enter v to display vowels");
    System.out.println("Enter c to display consonants");
    char c = sc.next().charAt(0);
    Display(st, c);
    sc.close();
  }
}