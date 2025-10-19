import java.util.Scanner;
import java.lang.String;
public class Array_1D_string_charPosition {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Size must be equal to 26!");
    System.out.println("Enter size for Char Array: ");
    int n = sc.nextInt();

    if(n != 26){
      System.out.println("\nEnter equal size!");
    }else{
      char c[] = new char[n];

      System.out.println("\nEnter A-Z characters");
      for(int i=0;i<n;i++){
        System.out.println("Enter character at index "+i);
        c[i] = sc.next().charAt(0);
      }
      System.out.println("\nChar Array: ");
      for(int i=0;i<n;i++){
        System.out.println("c["+i+"]="+c[i]);
      }

      System.out.println("\nEnter number of strings: ");
      int m = sc.nextInt();
      for(int k=1;k<=m;k++){
        System.out.println("\nEnter a string: ");
        String st = sc.next();
        st = st.toUpperCase();
        System.out.println("String in UpperCase: "+st);
        System.out.println();
        char c1='\u0000';
        for(int i=0;i<st.length();i++){
          c1 = st.charAt(i);
          for(int j=0;j<n;j++){
            if(c1 == c[j]){
              System.out.println("Character: "+c1+", Position: "+(j+1));
            }
          }
        }
      }
    }
    sc.close();
  }
}