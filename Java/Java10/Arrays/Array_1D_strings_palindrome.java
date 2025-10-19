import java.util.Scanner;
import java.lang.String;
import java.lang.StringBuffer;
public class Array_1D_strings_palindrome {
  public static void main(String[] args) {
    int f=0;
    String st="", st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Name Array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

    System.out.println("\nEnter Names: ");
    sc.nextLine();
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextLine();
    }
    System.out.println("\nName Array: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    /*for(int i=0;i<ar.length;i++){
      st = ar[i];
      st = st.toUpperCase();
      for(int j=st.length()-1;j>=0;j--){
        st1 = st1.concat(Character.toString(st.charAt(j)));
      }
      if(st.equals(st1)){
        st2 = st2.concat(st);
        st2 = st2.concat(" ");
        st1 = "";
        f = 1;
      }
    }*/

    for(int i=0;i<ar.length;i++){
      st = ar[i].toUpperCase();
      StringBuffer sb = new StringBuffer(st);
      st1 = sb.reverse().toString();
      if(st.equals(st1)){
        //st2 = st2.concat(sb.reverse().toString());
        st2 = st2.concat(st);
        st2 = st2.concat(" ");
        //st1 = "";
        f = 1;
      }
    }
  
    if(f == 0){
      System.out.println("\nNo Name is palindrome!");
    }else{
      //st1 = "";
      System.out.println("\nNames which are palindrome: ");
      for(int i=0;i<st2.length();i++){
        if(st2.charAt(i) != ' '){
          st1 = st1.concat(Character.toString(st2.charAt(i)));
        }else{
          System.out.println(st1);
          st1 = "";
        }
      }
    }
    sc.close();
  }
}