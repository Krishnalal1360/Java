import java.util.Scanner;

class string{

  private String s;

  public int len(String st){
    this.s = st;
    return s.length();
  }

  public int numberofwords(){
    int cs=1;
    char c='\u0000';
    for(int i=0;i<s.length();i++){
      c = s.charAt(i);
      if(c == ' '){
        cs = cs+1;
      }
    }
    return cs;
  }

}

public class Stringop extends string{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Stringop ob1 = new Stringop();
    System.out.println("\nEnter strings: ");
    String st = sc.nextLine();
    System.out.println("\nStrings: \n"+st);
    int l = ob1.len(st);
    System.out.println("Length of strings: "+l);
    int w = ob1.numberofwords();
    System.out.println("No. of words: "+w);
    sc.close();
  }
}