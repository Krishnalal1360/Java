import java.util.Scanner;
public class Char2 {
  public static void main(String[] args) {
    char c;
    int i;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a character: ");
    c = sc.next().charAt(0);
    i = (int)(c);
    if((i>=65 && i<=90)||(i>=97 && i<=122)){
      if(i>=65 && i<=90){
        System.out.println("Original character: "+c);
        i = i+32;
        c = (char)(i);
        System.out.println("LowerCase character: "+c);
      }else{
        System.out.println("Original character: "+c);
        i = i-32;
        c = (char)(i);
        System.out.println("UpperCase character: "+c);
      }
    }else{
      System.out.println("Enter UpperCase/LowerCase character!");
    }
    sc.close();
  }
}