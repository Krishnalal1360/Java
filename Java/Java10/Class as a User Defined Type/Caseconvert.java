import java.util.Scanner;
import java.lang.Character;
import java.lang.String;
public class Caseconvert {

  private String st="", rev="";

  private void getStr(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter strings: ");
    st = sc.nextLine();
    st = st.concat(" ");
  }

  private void convert(){
    int l=st.length()-1;
    char c='\u0000';
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c != ' '){
        if(Character.isUpperCase(c) == true){
          c = Character.toLowerCase(c);
          rev = rev.concat(Character.toString(c));
        }else if(Character.isLowerCase(c) == true){
          c = Character.toUpperCase(c);
          rev = rev.concat(Character.toString(c));
        }
      }else{
        if(i == l){

        }else{
          rev = rev.concat(" ");
        }
      }
    }
  }

  private void revStr(){
    System.out.println("\nStrings: \n"+st);
    System.out.println("Case changed Strings: \n"+rev);
  }

  public static void main(String[] args) {
    Caseconvert ob1 = new Caseconvert();
    ob1.getStr();
    ob1.convert();
    ob1.revStr();
    Caseconvert ob2 = new Caseconvert();
    ob2.getStr();
    ob2.convert();
    ob2.revStr();
  }
}