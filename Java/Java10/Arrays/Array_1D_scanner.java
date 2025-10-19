import java.util.Scanner;
public class Array_1D_scanner{
  public static void main(String[] args) {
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
    Scanner sc = new Scanner(System.in);
    //System.out.println("Enter the size for boolean array: ");
    //n = sc.nextInt();
    //bool = new Boolean[n];
    System.out.println("Enter the size for byte array: ");
    n = sc.nextInt();
    b = new byte[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      b[j] = sc.nextByte();
    }
    System.out.println("Byte elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("b["+j+"]="+b[j]);
    }

    System.out.println("\nEnter the size for short array: ");
    n = sc.nextInt();
    s = new short[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      s[j] = sc.nextShort();
    }
    System.out.println("Short elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("s["+j+"]="+s[j]);
    }

    System.out.println("\nEnter the size for char array: ");
    n = sc.nextInt();
    c = new char[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      c[j] = sc.next().charAt(0);
    }
    System.out.println("Char elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("c["+j+"]="+c[j]);
    }

    System.out.println("\nEnter the size for int array: ");
    n = sc.nextInt();
    i = new int[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      i[j] = sc.nextInt();
    }
    System.out.println("Int elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("i["+j+"]="+i[j]);
    }

    System.out.println("\nEnter the size for long array: ");
    n = sc.nextInt();
    l = new long[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      l[j] = sc.nextLong();
    }
    System.out.println("Long elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("l["+j+"]="+l[j]);
    }

    System.out.println("\nEnter the size for float array: ");
    n = sc.nextInt();
    f = new float[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      f[j] = sc.nextFloat();
    }
    System.out.println("Float elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("f["+j+"]="+f[j]);
    }

    System.out.println("\nEnter the size for double array: ");
    n = sc.nextInt();
    d = new double[n];
    System.out.println("Enter elements: ");
    for(int j=0;j<n;j++){
      d[j] = sc.nextDouble();
    }
    System.out.println("Double elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("d["+j+"]="+d[j]);
    }

    System.out.println("\nEnter the size for String array: ");
    n = sc.nextInt();
    st = new String[n];
    System.out.println("Enter elements: ");
    sc.nextLine();
    for(int j=0;j<n;j++){
      st[j] = sc.nextLine();
    }
    System.out.println("String elements are: ");
    for(int j=0;j<n;j++){
      System.out.println("st["+j+"]="+st[j]);
    }
    sc.close();
  }
}