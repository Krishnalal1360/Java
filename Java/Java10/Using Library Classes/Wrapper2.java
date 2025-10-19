import java.util.Scanner;
public class Wrapper2 {
  public static void main(String[] args) {
    boolean bool;
    byte b;
    short s;
    char c;
    int i;
    long l;
    float f;
    double d;
    String st, s1, st1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter boolean value: ");
    bool = sc.nextBoolean();
    System.out.println("bool="+bool);
    System.out.println(Boolean.valueOf(bool));
    s1 = Boolean.toString(bool);
    System.out.println("s1="+s1);

    System.out.println("Enter byte value: ");
    b = sc.nextByte();
    System.out.println("b="+b);
    System.out.println(Byte.valueOf(b));
    s1 = Byte.toString(b);
    System.out.println("s1="+s1);

    System.out.println("Enter short value: ");
    s = sc.nextShort();
    System.out.println("s="+s);
    System.out.println(Short.valueOf(s));
    s1 = Short.toString(s);
    System.out.println("s1="+s1);

    System.out.println("Enter a character: ");
    c = sc.next().charAt(0);
    System.out.println("c="+c);
    System.out.println(Character.valueOf(c));
    s1 = Character.toString(c);
    System.out.println("s1="+s1);

    System.out.println("Enter integer value: ");
    sc.nextLine();
    i = sc.nextInt();
    System.out.println("i="+i);
    System.out.println(Integer.valueOf(i));
    s1 = Integer.toString(i);
    System.out.println("s1="+s1);

    System.out.println("Enter long value: ");
    l = sc.nextLong();
    System.out.println("l="+l);
    System.out.println(Long.valueOf(l));
    s1 = Long.toString(l);
    System.out.println("s1="+s1);

    System.out.println("Enter float value: ");
    f = sc.nextFloat();
    System.out.println("f="+f);
    System.out.println(Float.valueOf(f));
    s1 = Float.toString(f);
    System.out.println("s1="+s1);

    System.out.println("Enter double value: ");
    d = sc.nextDouble();
    System.out.println("d="+d);
    System.out.println(Double.valueOf(d));
    s1 = Double.toString(d);
    System.out.println("s1="+s1);

    System.out.println("Enter a string: ");
    sc.nextLine();
    st = sc.next();
    System.out.println("st="+st);
    System.out.println(String.valueOf(st));

    System.out.println("Enter strings: ");
    sc.nextLine();
    st1 = sc.nextLine();
    System.out.println("st1="+st1);
    System.out.println(String.valueOf(st1));
    sc.close();
  }
}