import java.util.Scanner;
import java.lang.String;
public class Palindrome_word {
  public static void main(String[] args) {
    int l, f=0;
    char c, c1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    System.out.println("String: "+st);
    st = st.toLowerCase();
    System.out.println("String in LowerCase: "+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=(l/2);i++){
      c = st.charAt(i);
      for(int j=l-i;j>=(l/2);j--){
        c1 = st.charAt(j);
        if(c==c1){
          f = 0;
        }else{
          f=1;
        }
        if(j==(l-i)){
          break;
        }
      }
      if(f==1){
        break;
      }
    }
    if(f==0){
      System.out.println("String: "+st+" is Palindrome!");
    }else{
      System.out.println("String: "+st+" is not Palindrome!");
    }
    sc.close();
  }
}