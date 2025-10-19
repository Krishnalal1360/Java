import java.util.Scanner;
import java.lang.Character;
public class Char1 {
  public static void main(String[] args) {
    char c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a character: ");
    c = sc.next().charAt(0);
    if(Character.isLetter(c)==true){
      System.out.println("c="+c+" is a letter");
      if(Character.isUpperCase(c)){
        System.out.println("c="+c+" is a uppercase letter");
      }else{
        System.out.println("c="+c+" is a lowercase letter");
      }
    }else if(Character.isDigit(c)==true){
      System.out.println("c="+c+" is a digit");
    }else{
      System.out.println("c="+c+" is a special character");
    }
    sc.close();
  }
}