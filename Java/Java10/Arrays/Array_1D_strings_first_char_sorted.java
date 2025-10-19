import java.util.Scanner;
import java.lang.String;
//import java.lang.StringBuffer;
public class Array_1D_strings_first_char_sorted {
  public static void main(String[] args) {
    char c='\u0000';
    String st="";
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

    //storing first character of each name in StringBuffer sb
    /*StringBuffer sb = new StringBuffer();
    for(int i=0;i<ar.length;i++){
      sb = sb.append(ar[i].charAt(0));
      //st = st.concat(Character.toString(ar[i].charAt(0)));
    }*/
    //System.out.println("\nEach first character stored in StringBuffer is "+sb);

    //storing first character of each name in String st
    for(int i=0;i<ar.length;i++){
      st = st.concat((Character.toString(ar[i].charAt(0))));
    }
    //System.out.println("Each first character stored in String is "+st);

    //sorting characters in ascending order in string st
    /*for(int i=0;i<sb.length()-1;i++){
      for(int j=i+1;j<sb.length();j++){
        if(sb.charAt(j) < sb.charAt(i)){
          c = sb.charAt(i);
          sb.setCharAt(i, sb.charAt(j));
          sb.setCharAt(j, c);
        }
      }
    }*/

    //System.out.println("\nSorted characters in ascending order: "+sb);

    for(int i=0;i<st.length()-1;i++){
      for(int j=i+1;j<st.length();j++){
        if(st.charAt(j) < st.charAt(i)){
          c = st.charAt(i);
          st.replace(st.charAt(i), st.charAt(j));
          st.replace(st.charAt(j), c);
        }
      }
    }

    System.out.println("\nSorted characters in ascending order: "+st);
    sc.close();
  }
}
