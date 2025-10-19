import java.util.Scanner;
import java.lang.String;

public class Anagram_Strings {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter first string: ");
    String st1 = sc.next();
    st1 = st1.toUpperCase();
    System.out.println("Enter second string: ");
    String st2 = sc.next();
    st2 = st2.toUpperCase();
    char c1='\u0000', c2='\u0000';
    int f=0;
    if(st1.length() == st2.length()){
      for(int i=0;i<st1.length();i++){
        c1 = st1.charAt(i);
        f = 0;
        for(int j=0;j<st2.length();j++){
          c2 = st2.charAt(j);
          if(c1 == c2){
            f = 1;
            break;
          }
        }
        if(f == 0){
          break;
        }
      }
      if(f == 1){
        System.out.println("\nString "+st1+" and String "+st2+" are anagrams!");
      }else{
        System.out.println("\nString "+st1+" and String "+st2+" are not anagrams!");
      }
    }else{
      System.out.println("\nString "+st1+" and String "+st2+" are not anagrams!");
    }
    sc.close();
  }
}