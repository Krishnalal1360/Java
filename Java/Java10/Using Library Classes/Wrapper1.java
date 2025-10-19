import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
public class Wrapper1 {
  public static void main(String[] args) throws IOException {
    boolean bool;
    byte b;
    short s;
    char c;
    int i;
    long l;
    float f;
    double d;
    String st, s1;
    InputStreamReader read = new InputStreamReader(System.in);
    BufferedReader in = new BufferedReader(read);
    System.out.println("Enter boolean value: ");
    bool = Boolean.parseBoolean(in.readLine());
    System.out.println("bool="+bool);
    System.out.println(Boolean.valueOf(bool));
    s1 = Boolean.toString(bool);
    System.out.println("s1="+s1);

    System.out.println("Enter byte value: ");
    b = Byte.parseByte(in.readLine());
    System.out.println("b="+b);
    System.out.println(Byte.valueOf(b));
    s1 = Byte.toString(b);
    System.out.println("s1="+s1);

    System.out.println("Enter short value: ");
    s = Short.parseShort(in.readLine());
    System.out.println("s="+s);
    System.out.println(Short.valueOf(s));
    s1 = Short.toString(s);
    System.out.println("s1="+s1);

    System.out.println("Enter a character: ");
    c = (char)(in.read());
    System.out.println("c="+c);
    System.out.println(Character.valueOf(c));
    s1 = Character.toString(c);
    System.out.println("s1="+s1);

    System.out.println("Enter integer value: ");
    in.readLine();
    i = Integer.parseInt(in.readLine());
    System.out.println("i="+i);
    System.out.println(Integer.valueOf(i));
    s1 = Integer.toString(i);
    System.out.println("s1="+s1);

    System.out.println("Enter long value: ");
    l = Long.parseLong(in.readLine());
    System.out.println("l="+l);
    System.out.println(Long.valueOf(l));
    s1 = Long.toString(l);
    System.out.println("s1="+s1);

    System.out.println("Enter float value: ");
    f = Float.parseFloat(in.readLine());
    System.out.println("f="+f);
    System.out.println(Float.valueOf(f));
    s1 = Float.toString(f);
    System.out.println("s1="+s1);

    System.out.println("Enter double value: ");
    d = Double.parseDouble(in.readLine());
    System.out.println("d="+d);
    System.out.println(Double.valueOf(d));
    s1 = Double.toString(d);
    System.out.println("s1="+s1);

    System.out.println("Enter a string: ");
    st = in.readLine();
    System.out.println("st="+st);
    System.out.println(String.valueOf(st));
  }
}