//String, StringBuffer, StringBuilder implements CharSequence interface.
import java.lang.String;

public class String_Reference{

  public static String st1 = "Java";
  public static String st2 = "Python";

  public String st3 = "C++";
  public String st4 = "C";

  public static void changeReference(){
    System.out.println("Static Variables");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    String temp="";
    temp = st1;
    st1 = st2;
    st2 = temp;
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    System.out.println("Non-Static Variables");
    String_Reference ob = new String_Reference();
    System.out.println("st3="+ob.st3);
    System.out.println("st4="+ob.st4);
    temp = ob.st3;
    ob.st3 = ob.st4;
    ob.st4 = temp;
    System.out.println("st3="+ob.st3);
    System.out.println("st4="+ob.st4);
  }

  public static void main(String[] args){
    String_Reference.changeReference();
  }
}