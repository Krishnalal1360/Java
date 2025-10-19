import java.util.Scanner;
import java.lang.Character;
public class Character_Functions{
  public static void main(String[] args) {
    char c = '\u0000';
    boolean b = false;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a character: ");
    c = sc.next().charAt(0);
    System.out.println("Character is: "+c);
    b = Character.isLetter(c);
    System.out.println("Is Letter: "+b);
    b = Character.isDigit(c);
    System.out.println("Is Digit: "+b);
    b = Character.isLetterOrDigit(c);
    System.out.println("Is Letter or Digit: "+b);
    b = Character.isWhitespace(c);
    System.out.println("Is White Space: "+b);
    b = Character.isUpperCase(c);
    System.out.println("Is UpperCase: "+b);
    b = Character.isLowerCase(c);
    System.out.println("Is Lower Case: "+b);
    /*c=' ';
    System.out.println("Character is: "+c);
    b = Character.isWhitespace(c);
    System.out.println("Is White Space: "+b);*/
    c = Character.toUpperCase(c);
    System.out.println("UpperCase is: "+c);
    c = Character.toLowerCase(c);
    System.out.println("LowerCase is: "+c);
    sc.close();
  }
}