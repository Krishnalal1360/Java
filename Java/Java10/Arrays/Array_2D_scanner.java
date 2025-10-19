import java.util.Scanner;
public class Array_2D_scanner{
  public static void main(String[] args) {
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
    Scanner sc = new Scanner(System.in);
    //System.out.println("Enter the size for boolean array: ");
    //n = sc.nextInt();
    //bool = new Boolean[n];
    System.out.println("Byte array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    b = new byte[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<b.length;j++){
      for(int k=0;k<b[j].length;k++){
        b[j][k] = sc.nextByte();
      }
    }
    System.out.println("Byte elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("b["+j+"]["+k+"]="+b[j][k]);
    }

    System.out.println("\nShort array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    s = new short[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<s.length;j++){
      for(int k=0;k<s[j].length;k++){
        s[j][k] = sc.nextShort();
      }
    }
    System.out.println("Short elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("s["+j+"]["+k+"]="+s[j][k]);
    }

    System.out.println("\nChar array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    c = new char[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<c.length;j++){
      for(int k=0;k<c[j].length;k++){
        c[j][k] = sc.next().charAt(0);
      }
    }
    System.out.println("Char elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("c["+j+"]["+k+"]="+c[j][k]);
    }

    System.out.println("\nInt array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    i = new int[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<i.length;j++){
      for(int k=0;k<i[j].length;k++){
        i[j][k] = sc.nextInt();
      }
    }
    System.out.println("Int elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("i["+j+"]["+k+"]="+i[j][k]);
    }

    System.out.println("\nLong array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    l = new long[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<l.length;j++){
      for(int k=0;k<l[j].length;k++){
        l[j][k] = sc.nextLong();
      }
    }
    System.out.println("Long elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("l["+j+"]["+k+"]="+l[j][k]);
    }

    System.out.println("\nFloat array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    f = new float[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<f.length;j++){
      for(int k=0;k<f[j].length;k++){
        f[j][k] = sc.nextFloat();
      }
    }
    System.out.println("Float elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("f["+j+"]["+k+"]="+f[j][k]);
    }

    System.out.println("\nDouble array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    d = new double[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<d.length;j++){
      for(int k=0;k<d[j].length;k++){
        d[j][k] = sc.nextDouble();
      }
    }
    System.out.println("Double elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("d["+j+"]["+k+"]="+d[j][k]);
    }

    System.out.println("\nString array: ");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    st = new String[n][m];
    System.out.println("Enter elements: ");
    for(int j=0;j<st.length;j++){
      for(int k=0;k<st[j].length;k++){
        st[j][k] = sc.next();
      }
    }
    System.out.println("String elements are: ");
    for(int j=0;j<n;j++){
      for(int k=0;k<m;k++)
      System.out.println("st["+j+"]["+k+"]="+st[j][k]);
    }

    sc.close();
  }
}