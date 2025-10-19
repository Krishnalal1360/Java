import java.util.Scanner;
public class Scanner_Stream {
  public static void main(String[] args) {
    boolean bool;
    byte b;
    short s;
    char c;
    int i;
    long l;
    float f;
    double d;
    String st, st1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter boolean: ");
    bool=sc.nextBoolean();
    System.out.println("Enter byte: ");
    b=sc.nextByte();
    System.out.println("Enter short: ");
    s=sc.nextShort();
    System.out.println("Enter character: ");
    c=sc.next().charAt(0);
    System.out.println("Enter integer: ");
    i=sc.nextInt();
    System.out.println("Enter long: ");
    l=sc.nextLong();
    System.out.println("Enter float: ");
    f=sc.nextFloat();
    System.out.println("Enter double: ");
    d=sc.nextDouble();
    System.out.println("Enter string: ");
    st=sc.next();
    System.out.println("Enter strings: ");
    sc.nextLine();
    st1=sc.nextLine();
    System.out.println("Boolean value is "+bool);
    System.out.println("Byte value is "+b);
    System.out.println("Short value is "+s);
    System.out.println("Character is "+c);
    System.out.println("Integer value is "+i);
    System.out.println("Long value is "+l);
    System.out.println("Float value is "+f);
    System.out.println("Double value is "+d);
    System.out.println("String is "+st);
    System.out.println("Strings are "+st1);
    sc.close();
  }
}
