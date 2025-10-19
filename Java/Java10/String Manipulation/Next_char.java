import java.util.Scanner;
import java.lang.Character;
public class Next_char {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a character: ");
    char c = sc.next().charAt(0);
    System.out.println("Character is: "+c);
    if(Character.isUpperCase(c)==true){
      if(c=='Z'){
        c ='A';
        System.out.println("Next Character is: "+c);
      }else{
        c = (char)(c+1);
        System.out.println("Next Character is: "+c);
      }
    }else{
      if(c=='z'){
        c = 'a';
        System.out.println("Next Character is: "+c);
      }else{
        c = (char)(c+1);
        System.out.println("Next Character is: "+c);
      }
    }
    sc.close();
  }
}