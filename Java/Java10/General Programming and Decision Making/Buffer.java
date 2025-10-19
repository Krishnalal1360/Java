import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
public class Buffer{
  public static void main(String[] args) throws IOException {
    boolean bool;
    byte b;
    short s;
    char c;
    int i;
    long l;
    float f;
    double d;
    String st;
    InputStreamReader read = new InputStreamReader(System.in);
    BufferedReader in  = new BufferedReader(read);
    System.out.println("Enter boolean value: ");
    bool=Boolean.parseBoolean(in.readLine());
    System.out.println("Enter byte value: ");
    b=Byte.parseByte(in.readLine());
    System.out.println("Enter short value: ");
    s=Short.parseShort(in.readLine());
    System.out.println("Enter character: ");
    c=(char)(in.read());
    in.readLine();
    System.out.println("Enter integer value: ");
    i=Integer.parseInt(in.readLine());
    System.out.println("Enter long value: ");
    l=Long.parseLong(in.readLine());
    System.out.println("Enter float value: ");
    f=Float.parseFloat(in.readLine());
    System.out.println("Enter double value: ");
    d=Double.parseDouble(in.readLine());
    System.out.println("Enter string: ");
    st=in.readLine();
    System.out.println("Boolean value is "+bool);
    System.out.println("Byte value is "+b);
    System.out.println("Short value is "+s);
    System.out.println("Character is "+c);
    System.out.println("Integer value is "+i);
    System.out.println("Long value is "+l);
    System.out.println("Float value is "+f);
    System.out.println("Double value is "+d);
    System.out.println("String is "+st);
  }
}