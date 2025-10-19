import java.util.Scanner;
import java.lang.Integer;
import java.lang.String;
import java.lang.StringBuffer;
import java.lang.Math;

public class decimalBinary_binaryDecimal {

  static private void Binary(int d){
    int r=0;
    String st="";
    System.out.println("\nDecimal number: "+d);
    if(d < 0){
      System.out.println("Invalid input!");
    }else if(d == 0){
      System.out.println("Binary number: 000");
    }else{
      while(d > 0){
        r = d%2;
        st = st.concat(Integer.toString(r));
        d = d/2;
      }
      StringBuffer sb = new StringBuffer(st);
      st = sb.reverse().toString();
      d = Integer.parseInt(st);
      System.out.println("Binary number: "+d);
    }
  }

  static private void Decimal(int b){
    System.out.println("\nBinary: "+b);
    String st="";
    st = Integer.toString(b);
    int l = st.length()-1;
    int sum=0, d=0;
    for(int i=0;i<=l;i++){
      d = Integer.parseInt(Character.toString(st.charAt(i)));
      sum = sum+(d*((int)(Math.pow(2, l-i))));
    }
    System.out.println("Decimal: "+sum);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a positive decimal number: ");
    int d = sc.nextInt();
    Binary(d);
    System.out.println("\nEnter a binary number: ");
    int b = sc.nextInt();
    String st = Integer.toString(b);
    char c='\u0000';
    int f=0;
    for(int i=0;i<st.length();i++){
      c = st.charAt(i);
      if((c == '1') || (c == '0')){
        continue;
      }else{
        f = 1;
        break;
      }
    }
    if(f == 1){
      System.out.println("\nInvalid binary number!");
    }else{
      Decimal(b);
    }
    sc.close();
  }
}