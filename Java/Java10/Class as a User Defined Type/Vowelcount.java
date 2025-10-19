import java.util.Scanner;
import java.lang.Character;
import java.lang.String;

public class Vowelcount {

  private String st="";
  private int count=0;

  private void getStr(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter strings: ");
    st = sc.nextLine();
  }

  private void getVowel(){
    int l=st.length()-1;
    char c='\u0000';
    String st1="";
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      st1 = Character.toString(c);
      if(st1.equalsIgnoreCase("a") || st1.equalsIgnoreCase("e") || st1.equalsIgnoreCase("i") || st1.equalsIgnoreCase("o") || st1.equalsIgnoreCase("u")){
        count = count+1;
      }
    }
  }

  private void display(){
    System.out.println("\nStrings: \n"+st);
    System.out.println("Number of vowels: "+count);
  }

  public static void main(String[] args) {
    Vowelcount ob1 = new Vowelcount();
    ob1.getStr();
    ob1.getVowel();
    ob1.display();
  }
}