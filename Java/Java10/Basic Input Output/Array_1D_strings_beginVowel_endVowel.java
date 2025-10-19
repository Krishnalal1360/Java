import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Array_1D_strings_beginVowel_endVowel {
  public static void main(String[] args) {

    int f=0;
    char c[];
    String st="", st1="", st2="", st3="";

    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

    System.out.println("\nEnter strings: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.next();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    for(int i=0;i<ar.length;i++){
      st = ar[i];
      st1 = Character.toString(st.charAt(0));
      st2 = Character.toString(st.charAt(st.length()-1));
      if((st1.equalsIgnoreCase("A")) || (st1.equalsIgnoreCase("E")) || (st1.equalsIgnoreCase("I")) || (st1.equalsIgnoreCase("O")) || (st1.equalsIgnoreCase("U"))){
        if((st2.equalsIgnoreCase("A")) || (st2.equalsIgnoreCase("E")) || (st2.equalsIgnoreCase("I")) || (st2.equalsIgnoreCase("O")) || (st2.equalsIgnoreCase("U"))){
          st3 = st3.concat(st);
          st3 = st3.concat(" ");
          f = 1;
        }
      }
    }

    if(f == 0){
      System.out.println("\nNo strings begins and ends with a vowel!");
    }else{
      c = st3.toCharArray();
      st = "";
      System.out.println("\nStrings begins and ends with a vowel: ");
      for(char i: c){
        if(i != ' '){
          st = st.concat(Character.toString(i));
        }else{
          System.out.println(st);
          st = "";
        }
      }
    }
    
    sc.close();
  }
}