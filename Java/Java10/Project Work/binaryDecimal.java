import java.util.Scanner;
import java.lang.String;
import java.lang.StringBuffer;
import java.lang.Integer;
import java.lang.Math;

public class binaryDecimal {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a binary number: ");
    int n = sc.nextInt();
    System.out.println("\nBinary number: "+n);
    String st = Integer.toString(n);
    StringBuffer sb = new StringBuffer(st);
    st = sb.reverse().toString();
    char c='\u0000';
    n = 0;
    String st1="";
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      st1 = Character.toString(c);
      n = n+(Integer.parseInt(st1)*(int)(Math.pow(2, i)));
    }
    System.out.println("Decimal number: "+n);
    sc.close();
  }
}