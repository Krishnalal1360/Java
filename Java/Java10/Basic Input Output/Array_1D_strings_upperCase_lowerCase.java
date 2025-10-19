import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Array_1D_strings_upperCase_lowerCase {
  public static void main(String[] args) {

    int uc=0, lc=0;
    char c='\u0000';
    String st="";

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

    for(int i=0;i<ar.length;i++){
      st = ar[i];
      uc = 0;
      lc = 0;
      for(int j=0;j<st.length();j++){
        c = st.charAt(j);
        if(Character.isUpperCase(c)){
          uc = uc+1;
        }else if(Character.isLowerCase(c)){
          lc = lc+1;
        }else{
          continue;
        }
      }

      System.out.println("\nString: "+st);
      System.out.println("Number of UpperCase letters: "+uc);
      System.out.println("Number of LowerCase letters: "+lc);
    }
    sc.close();
  }
}