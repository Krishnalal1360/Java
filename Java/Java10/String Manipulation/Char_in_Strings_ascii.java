import java.util.Scanner;
import java.lang.String;
public class Char_in_Strings_ascii {
  public static void main(String[] args) {
    int l, j, uc=0, lc=0, d=0, s=0;
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter strings: ");
    String st = new String(sc.nextLine());
    System.out.println("Strings: "+st);
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      j = (int)(c);
      if((j>=65 && j<=90)||(j>=97 && j<=122)){
        if(j>=65 && j<=90){
          uc = uc+1;
        }else{
          lc = lc+1;
        }
      }else if(j>=48 && j<=57){
        d = d+1;
      }else if(j==32){

      }else{
        s = s+1;
      }
    }
    System.out.println("Number of Uppercase letters: "+uc);
    System.out.println("Number of Lowercase letters: "+lc);
    System.out.println("Number of Digits: "+d);
    System.out.println("Number of Special characters: "+s);
    sc.close();
  }
}