import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

import java.lang.Byte;
import java.lang.Short;
//import java.lang.Character;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Float;
import java.lang.Double;
import java.lang.String;

public class Array_1D_buffer_reader{
  public static void main(String[] args) throws IOException{
    //boolean bool[];
    byte b[];
    short s[];
    char c[];
    int i[];
    long l[];
    float f[];
    double d[];
    String st[];
    int n;
    InputStreamReader read  = new InputStreamReader(System.in);
    BufferedReader in = new BufferedReader(read);
    //System.out.println("Enter the size for boolean array: ");
    //n = Integer.parseInt(in.readLine());
    //bool = new Boolean[n];
    System.out.println("Enter the size for byte array: ");
    n = Integer.parseInt(in.readLine());
    b = new byte[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      b[j] = Byte.parseByte(in.readLine());
    }
    System.out.println("Byte elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("b["+j+"]="+b[j]);
    }

    System.out.println("\nEnter the size for short array: ");
    n = Integer.parseInt(in.readLine());
    s = new short[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      s[j] = Short.parseShort(in.readLine());
    }
    System.out.println("Short elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("s["+j+"]="+s[j]);
    }

    System.out.println("\nEnter the size for char array: ");
    n = Integer.parseInt(in.readLine());
    c = new char[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      c[j] = (char)(in.read());
      in.readLine();
    }
    System.out.println("Char elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("c["+j+"]="+c[j]);
    }

    System.out.println("\nEnter the size for int array: ");
    n = Integer.parseInt(in.readLine());
    i = new int[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      i[j] = Integer.parseInt(in.readLine());
    }
    System.out.println("Int elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("i["+j+"]="+i[j]);
    }

    System.out.println("\nEnter the size for long array: ");
    n = Integer.parseInt(in.readLine());
    l = new long[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      l[j] = Long.parseLong(in.readLine());
    }
    System.out.println("Long elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("l["+j+"]="+l[j]);
    }

    System.out.println("\nEnter the size for float array: ");
    n = Integer.parseInt(in.readLine());
    f = new float[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      f[j] = Float.parseFloat(in.readLine());
    }
    System.out.println("Float elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("f["+j+"]="+f[j]);
    }

    System.out.println("\nEnter the size for double array: ");
    n = Integer.parseInt(in.readLine());
    d = new double[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      d[j] = Double.parseDouble(in.readLine());
    }
    System.out.println("Double elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("d["+j+"]="+d[j]);
    }

    System.out.println("\nEnter the size for String array: ");
    n = Integer.parseInt(in.readLine());
    st = new String[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      st[j] = in.readLine();
    }
    System.out.println("String elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("st["+j+"]="+st[j]);
    }
  }
}