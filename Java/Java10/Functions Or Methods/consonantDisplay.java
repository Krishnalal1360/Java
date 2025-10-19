import java.util.Scanner;
public class consonantDisplay {

  static private void Consonant(String st){
    int f=0;
    char c='\u0000';
    System.out.println("String: "+st);
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    System.out.println("\nConsonants: ");
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      if((c != 'A') && (c != 'E') && (c != 'I') && (c != 'O') && (c != 'U')){
        f = 1;
        System.out.println(c);
      }
    }
    if(f == 0){
      System.out.println("No consonants found!");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = sc.next();
    Consonant(st);
    sc.close();
  }
}