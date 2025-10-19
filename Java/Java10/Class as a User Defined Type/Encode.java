import java.util.Scanner;
import java.lang.String;
import java.lang.Character;

public class Encode {

  private String s="", es="";

  private void input(String st){
    this.s = st;
  }

  private void perform(int move){
    int l=s.length()-1;
    int ascii=0;
    char c='\u0000';
    for(int i=0;i<=l;i++){
      c = s.charAt(i);
      ascii = (int)(c);
      ascii = ascii+move;
      while((ascii > 90) || (ascii < 65)){
        if(ascii > 90){
          ascii = ascii-26;
        }else if(ascii < 65){
          ascii = ascii+26;
        }
      }
      c = (char)(ascii);
      es = es.concat(Character.toString(c));
    }
  }

  private void display(){
    System.out.println("\nString in UpperCase: "+s);
    System.out.println("Encoded String: "+es);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = sc.next();
    st = st.toUpperCase();
    System.out.println("Enter number of move: ");
    int move = sc.nextInt();
    Encode ob1 = new Encode();
    ob1.input(st);
    ob1.perform(move);
    ob1.display();

    System.out.println("\nEnter a string: ");
    st = sc.next();
    st = st.toUpperCase();
    System.out.println("Enter number of move: ");
    move = sc.nextInt();
    Encode ob2 = new Encode();
    ob2.input(st);
    ob2.perform(move);
    ob2.display();
    sc.close();
  }
}