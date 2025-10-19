import java.lang.Boolean;
import java.lang.Byte;
import java.lang.Character;
import java.lang.Short;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Float;
import java.lang.Double;

public class Autoboxing{
  
  public static void main(String[] args){
    boolean b = true;
    Boolean b1 = b;
    System.out.println("b1: "+b1.booleanValue());
    //
    byte by = 1;
    Byte by1 = by;
    System.out.println("by1: "+by1.byteValue());
    //
    char ch = 'a';
    Character ch1 = ch;
    System.out.println("ch1: "+ch1.charValue());
    //
    short sh = 2;
    Short sh1 = sh;
    System.out.println("sh1: "+sh1.shortValue());
    //
    int i = 3;
    Integer i1 = i;
    System.out.println("i1: "+i1.intValue());
    //
    long l = 4;
    Long l1 = l;
    System.out.println("l1: "+l1.longValue());
    //
    float f = 5.5f;
    Float f1 = f;
    System.out.println("f1: "+f1.floatValue());
    //
    double d = 6.5;
    Double d1 = d;
    System.out.println("d1: "+d1.doubleValue());
  }
}