import java.io.PrintWriter;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

import java.lang.Boolean;
import java.lang.Byte;
import java.lang.Short;
//import java.lang.Character;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Float;
import java.lang.Double;
import java.lang.String;

public class Print_Writer_BufferedReader {
  public static void main(String[] args) throws IOException{
    boolean bool=false;
    byte b=0;
    short s=0;
    char c='\u0000';
    int i=0;
    long l=0l;
    float f=0.0f;
    double d=0.0d;
    String st="";
    //PrintWriter pw = new PrintWriter(OutputStream output, boolean flushIfNewline);
    PrintWriter pw = new PrintWriter(System.out, true);
    System.out.println("pw="+pw);

    InputStreamReader read = new InputStreamReader(System.in);
    BufferedReader in = new BufferedReader(read);

    System.out.println("Enter a boolean: ");
    bool = Boolean.parseBoolean(in.readLine());
    pw.println("bool="+bool);

    System.out.println("Enter a byte: ");
    b = Byte.parseByte(in.readLine());
    pw.println("b="+b);

    System.out.println("Enter a short: ");
    s = Short.parseShort(in.readLine());
    pw.println("s="+s);

    System.out.println("Enter a char: ");
    c = (char)(in.read());
    pw.println("c="+c);

    System.out.println("Enter an int: ");
    in.readLine();
    i = Integer.parseInt(in.readLine());
    pw.println("i="+i);

    System.out.println("Enter a long: ");
    l = Long.parseLong(in.readLine());
    pw.println("l="+l);

    System.out.println("Enter a float: ");
    f = Float.parseFloat(in.readLine());
    pw.println("f="+f);

    System.out.println("Enter a double: ");
    d = Double.parseDouble(in.readLine());
    pw.println("d="+d);

    System.out.println("Enter a String: ");
    st = in.readLine();
    pw.println("st="+st);

    read.close();
    in.close();
  }
}