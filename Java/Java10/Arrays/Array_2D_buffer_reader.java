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

public class Array_2D_buffer_reader{
  public static void main(String[] args) throws IOException{
    //boolean bool[];
    byte b[][];
    short s[][];
    char c[][];
    int i[][];
    long l[][];
    float f[][];
    double d[][];
    String st[][];
    int n=0, m=0;
    InputStreamReader read  = new InputStreamReader(System.in);
    BufferedReader in = new BufferedReader(read);
    //System.out.println("Enter the size for boolean array: ");
    //n = Integer.parseInt(in.readLine());
    //bool = new Boolean[n];
    System.out.println("Byte array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    b = new byte[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<b.length;j++){
      for(int k=0;k<b[j].length;k++)
      b[j][k] = Byte.parseByte(in.readLine());
    }
    System.out.println("Byte elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("b["+j+"]["+k+"]="+b[j][k]);
    }

    System.out.println("\nShort array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    s = new short[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<s.length;j++){
      for(int k=0;k<s[j].length;k++)
      s[j][k] = Short.parseShort(in.readLine());
    }
    System.out.println("Short elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("s["+j+"]["+k+"]="+s[j][k]);
    }

    System.out.println("\nChar array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    c = new char[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<c.length;j++){
      for(int k=0;k<c[j].length;k++){
        c[j][k] = (char)(in.read());
        in.readLine();
      }
    }
    System.out.println("Char elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("c["+j+"]["+k+"]="+c[j][k]);
    }

    System.out.println("\nInt array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    i = new int[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<i.length;j++){
      for(int k=0;k<i[j].length;k++){
        i[j][k] = Integer.parseInt(in.readLine());
      }
    }
    System.out.println("Int elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("i["+j+"]["+k+"]="+i[j][k]);
    }

    System.out.println("\nLong array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    l = new long[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<l.length;j++){
      for(int k=0;k<l[j].length;k++){
        l[j][k] = Long.parseLong(in.readLine());
      }
    }
    System.out.println("Long elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("l["+j+"]["+k+"]="+l[j][k]);
    }

    System.out.println("\nFloat array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    f = new float[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<f.length;j++){
      for(int k=0;k<f[j].length;k++){
        f[j][k] = Float.parseFloat(in.readLine());
      }
    }
    System.out.println("Float elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("f["+j+"]["+k+"]="+f[j][k]);
    }

    System.out.println("\nDouble array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    d = new double[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<d.length;j++){
      for(int k=0;k<d[j].length;k++){
        d[j][k] = Double.parseDouble(in.readLine());
      }
    }
    System.out.println("Double elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("d["+j+"]["+k+"]="+d[j][k]);
    }

    System.out.println("\nString array: ");
    System.out.println("Enter the number of rows: ");
    n = Integer.parseInt(in.readLine());
    System.out.println("Enter number of columns: ");
    m = Integer.parseInt(in.readLine());
    st = new String[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<st.length;j++){
      for(int k=0;k<st[j].length;k++){
        st[j][k] = (in.readLine());
      }
    }
    System.out.println("Int elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("st["+j+"]["+k+"]="+st[j][k]);
    }
  }
}