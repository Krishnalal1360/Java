import java.util.Scanner;
public class stringPalindrome {

  static private void Palindrome(String st){
    System.out.println("String: "+st);
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    int f=0;
    int l = st.length()-1;
    char c1='\u0000', c2='\u0000';
    for(int i=0;i<l/2;i++){
      c1 = st.charAt(i);
      c2 = st.charAt(l-i);
      if(c1 != c2){
        f = 1;
        break;
      }
    }
    if(f == 0){
      System.out.println("String "+st+" is Palindrome!");
    }else{
      System.out.println("String "+st+" is not Palindrome!");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = sc.next();
    Palindrome(st);
    sc.close();
  }
}