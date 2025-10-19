import java.lang.String;
import java.util.Scanner;

public class Split_Regex{
  
  public static void main(String[] args){
    String txt = "", regx = "";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a text: ");
    txt = sc.nextLine();
    System.out.println("Enter regex pattern inside \"[]\": ");
    regx = sc.nextLine();
    String ar[] = txt.split(regx);
    System.out.println("Number of tokens: "+ar.length);
    System.out.println("Tokens in ar are: ");
    for(String i: ar){
      System.out.println(i);
    } 
  }
}