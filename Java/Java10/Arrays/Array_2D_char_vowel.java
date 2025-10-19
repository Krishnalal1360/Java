import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Array_2D_char_vowel {
  public static void main(String[] args) {
    char c='\u0000';
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter dimensions");
    System.out.println("Enter number of rows: ");
    int n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m = sc.nextInt();
    char ar[][] = new char[n][m];

    System.out.println("\nEnter characters: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        ar[i][j] = sc.next().charAt(0);
      }
    }

    System.out.println("\nMatrix: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        System.out.print(ar[i][j]+" ");
      }
      System.out.println();
    }

    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        c = ar[i][j];
        st = Character.toString(c);
        if((st.equalsIgnoreCase("A")) || (st.equalsIgnoreCase("E")) || (st.equalsIgnoreCase("I")) || (st.equalsIgnoreCase("O")) || (st.equalsIgnoreCase("U"))){
          System.out.println("ar["+i+"]["+j+"]="+ar[i][j]+" is Vowel");
        }else{
          System.out.println("ar["+i+"]["+j+"]="+ar[i][j]+" is Consonant");
        }
      }
    }
    sc.close();
  }
}