import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.lang.Integer;
public class Numbers_negativeBeforePositive_sameOrder {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter number of numbers: ");
    int n = sc.nextInt();

    int i=1, num=0;
    char c1='\u0000', c2='\u0000';
    String st1="", st2="", st3="";
    while(i <= n){
      System.out.println("\nEnter a positive/negative number: ");
      if(sc.hasNextInt() == true){
        num = sc.nextInt();
        if(num < 0){
          st1 = st1.concat(Integer.toString(num));
          st1 = st1.concat(" ");
        }else{
          st2 = st2.concat(Integer.toString(num));
          st2 = st2.concat(" ");
        }
      }
      i = i+1;
    }
    sc.close();
    System.out.println("\nNumbers: \n");
    for(i=0;i<st1.length();i++){
      c1 = st1.charAt(i);
      if(c1 != ' '){
        st3 = st3.concat(Character.toString(c1));
      }else{
        System.out.print(st3+", ");
        st3 = "";
      }
    }

    for(i=0;i<st2.length();i++){
      c2 = st2.charAt(i);
      if(c2 != ' '){
        st3 = st3.concat(Character.toString(c2));
      }else{
        if(i == st2.length()-1){
          System.out.print(st3);
        }else{
          System.out.print(st3+", ");
        }
        st3 = "";
      }
    }
  }
}