import java.util.IllegalFormatConversionException;
import java.util.Locale;

public class String_Format{

  public void method1(){
    String st = "Hello! I am %s.\nI am %d years old.";
    try{
      String result = String.format(st, "Alex", 23);
      System.out.println(result);
      result = String.format(st, 23, "Alex");
      System.out.println(result);
    }catch(IllegalFormatConversionException e){
      System.out.println("\nIllegal Format Conversion Exception Handling");
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void method2(){
    String st = "123456789";
    System.out.println();
    String result = String.format(Locale.US,"In US Format, number is %d", Integer.parseInt(st));
    System.out.println(result);
    result = String.format(Locale.CHINESE,"In Chinese Format, number is %d", Integer.parseInt(st));
    System.out.println(result);
    result = String.format(Locale.FRANCE, "In France Format, number is %d", Integer.parseInt(st));
    System.out.println(result);
    result = String.format(Locale.GERMAN, "In German Format, number is %d", Integer.parseInt(st));
    System.out.println(result);
    result = String.format(Locale.ITALY, "In Italy Format, number is %d", Integer.parseInt(st));
    System.out.println(result);
    result = String.format(Locale.JAPAN, "In Japan Format, number is %d", Integer.parseInt(st));
    System.out.println(result);
  }

  public void format_specifier(){
    String st = "Alex Christ";
    int it = 23;
    float fl = 45.567f;
    char ch = 'M';
    boolean bl = false;
    int h1 = 15;
    int h2 = 15;
    int o1 = 7;
    int o2 = 8;
    float fl1 = 125000f;
    float fl2 = 123.456f;
    String result = String.format("Name: %s", st);
    System.out.println(result);
    result = String.format("Age: %d", it);
    System.out.println(result);
    result = String.format("Weight: %f", fl);
    System.out.println(result);
    result = String.format("Gender: %c", ch);
    System.out.println(result);
    result = String.format("Married: %b", bl);
    System.out.println(result);
    result = String.format("Hexadecimal lowercase value: %x", h1);
    System.out.println(result);
    result = String.format("Hexadecimal uppercase value: %X", h2);
    System.out.println(result);
    result = String.format("Octal value: %o", o1);
    System.out.println(result);
    result = String.format("Octal value: %o", o2);
    System.out.println(result);
    result = String.format("Scientific notation lowercase value: %e", fl1);
    System.out.println(result);
    result = String.format("Scientific notation uppercase value: %E", fl2);
    System.out.println(result);
    result = String.format("Percentage notation: 82.45%%");
    System.out.println(result);
    result = String.format("Newline format: New%nLine");
    System.out.println(result);
  }

  public void width_precision_modifier(){
    String st = "%5d";
    System.out.println("Number right aligned");
    String result = String.format(st, 15);
    System.out.println(result);
    st = "%-5d";
    System.out.println("Number left aligned");
    result = String.format(st, 15);
    System.out.println(result);
    st = "%05d";
    System.out.println("Number right aligned with 0 padded");
    result = String.format(st, 15);
    System.out.println(result);
    st = "%.2f";
    result = String.format(st, 15.4567);
    System.out.println(result);
  }

  public void argument_indexing(){
    String st = "%2$s %1$s %3$s";
    String result = String.format(st, "Alex", "Darwin", "Christ");
    System.out.println(result);
  }

  public static void main(String[] args){
    String_Format ob = new String_Format();
    ob.method1();
    ob.method2();
    ob.format_specifier();
    ob.width_precision_modifier();
    ob.argument_indexing(); 
  }
}