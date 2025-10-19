import java.util.Scanner;
import java.lang.Character;
public class Pattern7 {
  public static void main(String[] args) {
    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a character: ");
    char c = sc.next().charAt(0);
    c = Character.toUpperCase(c);
    System.out.println("Character in UpperCase: "+c);
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("\nPattern: ");
    for(int i=0;i<=n;i++){
      for(int j=0;j<=i;j++){
        System.out.print(c);
        c = (char)(c+1);
      }
      System.out.println();
    }
    sc.close();
  }
}