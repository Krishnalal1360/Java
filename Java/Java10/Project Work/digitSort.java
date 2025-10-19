import java.util.Scanner;
import java.lang.String;
//import java.lang.StringBuffer;

public class digitSort {

  static public String st="";

  static public void sort1(String st){
    System.out.println("\nString: "+st);
    char c[] = st.toCharArray();
    char temp;
    for(int i=0;i<c.length-1;i++){
      temp = c[i];
      for(int j=i+1;j<c.length;j++){
        if(c[j] < c[i]){
          c[i] = c[j];
          c[j] = temp;
          temp = c[i];
        }
      }
    }
    StringBuffer sb = new StringBuffer();
    for(int i=0;i<c.length;i++){
      sb.append(c[i]);
    }
    st = sb.toString();
    System.out.println("Sorted String: "+st);
  }

  static public void sort2(String st){
    System.out.println("\nString: "+st);
    StringBuffer sb = new StringBuffer(st);
    char c1='\u0000', c2='\u0000';
    for(int i=0;i<sb.length()-1;i++){
      c1 = sb.charAt(i);
      for(int j=i+1;j<sb.length();j++){
        c2 = sb.charAt(j);
        if(c2 < c1){
          sb.setCharAt(i, c2);
          sb.setCharAt(j, c1);
          c1 = c2;
        }
      }
    }
    st = sb.toString();
    System.out.println("\nSorted String: "+st);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    st = sc.next();
    sort1(st);
    System.out.println("\nEnter a string: ");
    st = sc.next();
    sort2(st);
    sc.close();
  }
}
