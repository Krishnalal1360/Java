import java.util.Scanner;
import java.lang.StringBuffer;
import java.lang.String;
import java.lang.Character;
public class Count {

  private String s="";
  private int t1, t2;

  private void input(String st){
    this.s = st;
    this.t1 = 0;
    this.t2 = 0;
  }

  private void countwords(){
    int l=s.length()-1;
    char c = '\u0000';
    for(int i=0;i<=l;i++){
      c = s.charAt(i);
      if(c == ' '){
        c = s.charAt(i+1);
        if(Character.isUpperCase(c) == true){
          t1 = t1+1;
        }else if(Character.isLowerCase(c) == true){
          t2 = t2+1;
        }
      }
    }
  }

  private void display(){
    System.out.println("\nStrings: \n"+s);
    System.out.println("Number of strings started with UpperCase Character: "+t1);
    System.out.println("Number of strings started with LowerCase Character: "+t2);
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter strings: ");
    String st = sc.nextLine();
    StringBuffer sb = new StringBuffer(st);
    st = sb.insert(0, " ").toString();
    Count ob1 = new Count();
    ob1.input(st);
    ob1.countwords();
    ob1.display();

    System.out.println("\nEnter strings: ");
    st = sc.nextLine();
    sb = new StringBuffer(st);
    st = sb.insert(0, " ").toString();
    Count ob2 = new Count();
    ob2.input(st);
    ob2.countwords();
    ob2.display();

    sc.close();
  }
}