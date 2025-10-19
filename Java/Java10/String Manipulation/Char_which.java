import java.util.Scanner;
//import java.lang.Character;
public class Char_which {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a character: ");
    char c = sc.next().charAt(0);
    System.out.println("Character is: "+c);
    if((c>='A' && c<='Z')||(c>='a' && c<='z')){
      System.out.println("Letter is: "+c);
      if(c>='A' && c<='Z'){
        System.out.println("UpperCase is: "+c);
      }else{
        System.out.println("LowerCase is: "+c);
      }
    }else if(c>='0' && c<='9'){
      System.out.println("LowerCase is: "+c);
    }else{
      System.out.println("Special Character is: "+c);
    }
    sc.close();
  }
}