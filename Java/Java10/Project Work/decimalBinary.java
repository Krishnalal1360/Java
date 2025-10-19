import java.util.Scanner;
import java.lang.String;
import java.lang.Integer;
import java.lang.StringBuffer;

public class decimalBinary {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int n = sc.nextInt();
    System.out.println("\nDecimal number: "+n);
    int r=0;
    String st="";
    while(n>0){
      r = n%2;
      st = st.concat(Integer.toString(r));
      n = n/2;
    }
    StringBuffer sb = new StringBuffer(st);
    st = sb.reverse().toString();
    n = Integer.parseInt(st);
    System.out.println("Binary number: "+n);
    sc.close();
  }
}