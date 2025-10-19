import java.lang.StringBuffer;
import java.lang.String;
import java.util.Scanner;
public class String_Buffer {
  public static void main(String[] args) {
    String s;
    String st2="";
    Scanner sc = new Scanner(System.in);
    String st1 = new String();
    StringBuffer sb1 = new StringBuffer();
    System.out.println("st1="+st1);
    System.out.println("st1="+String.valueOf(st1));
    System.out.println("st2="+st2);
    System.out.println("st2="+String.valueOf(st2));
    System.out.println("sb1="+sb1);
    String st3 = new String("String");
    System.out.println("st3="+st3);
    System.out.println("st3="+String.valueOf(st3));
    StringBuffer sb2 = new StringBuffer("String Buffer");
    System.out.println("sb2="+sb2);
    s = "Java";
    System.out.println("s="+s);
    s = "JAVA";
    System.out.println("s="+s);
    System.out.println("s.length="+s.length());
    StringBuffer b = new StringBuffer("Java");
    System.out.println("b="+b);
    System.out.println("b.length="+b.length());
    sc.close();
  }
}