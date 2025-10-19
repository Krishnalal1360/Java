import java.util.Scanner;
public class Characters {

  static private String st="";
  private int uc=0, lc=0, d=0, ws=0, s=0;

  private void input(String st){
    Characters.st = st;
  }

  private void check_print(){
    int l=st.length()-1;
    char c='\u0000';
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(Character.isUpperCase(c) == true){
        uc = uc+1;
      }else if(Character.isLowerCase(c) == true){
        lc = lc+1;
      }else if(Character.isDigit(c) == true){
        d = d+1;
      }else if(Character.isWhitespace(c) == true){
        ws = ws+1;
      }else{
        s = s+1;
      }
    }
    System.out.println("\nStrings: \n"+st);
    System.out.println("Uppercase characters: "+uc);
    System.out.println("Lowercase characters: "+lc);
    System.out.println("Digits: "+d);
    System.out.println("White spaces: "+ws);
    System.out.println("Special characters: "+s);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Characters ob1 = new Characters();
    System.out.println("\nEnter strings: ");
    st = sc.nextLine();
    ob1.input(st);
    ob1.check_print();

    Characters ob2 = new Characters();
    System.out.println("\nEnter strings: ");
    st = sc.nextLine();
    ob2.input(st);
    ob2.check_print();
    sc.close();
  }
}
