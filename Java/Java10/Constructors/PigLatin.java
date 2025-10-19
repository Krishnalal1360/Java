import java.util.Scanner;
import java.lang.String;
import java.lang.Character;

public class PigLatin {

  private String wd;

  private PigLatin(){
    this.wd = "";
  }

  private void input(String wd){
    this.wd = wd;
  }

  private void display(){
    int f=0, id=0;
    char c='\u0000', c1='\u0000';
    String fs="", ls="ay", v="aeiouAEIOU", es="";
    for(int i=0;i<wd.length();i++){
      c = wd.charAt(i);
      for(int j=0;j<v.length();j++){
        c1 = v.charAt(j);
        if(c == c1){
          f = 1;
          break;
        }
      }
      if(f == 1){
        id = i;
        break;
      }
      fs = fs.concat(Character.toString(c));
    }
    es = wd.substring(id, wd.length());
    es = es.concat(fs);
    es = es.concat(ls);
    System.out.println("\nWord: "+wd);
    System.out.println("PigLatin Word: "+es);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    PigLatin ob1 = new PigLatin();
    System.out.println("\nEnter a word: ");
    String wd = sc.next();
    ob1.input(wd);
    ob1.display();
    sc.close();
  }
}