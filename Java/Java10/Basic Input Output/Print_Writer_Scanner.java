import java.io.PrintWriter;
import java.io.IOException;

import java.util.Scanner;

public class Print_Writer_Scanner {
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

    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a boolean: ");
    bool = sc.nextBoolean();
    pw.println("bool="+bool);

    System.out.println("Enter a byte: ");
    b = sc.nextByte();
    pw.println("b="+b);

    System.out.println("Enter a short: ");
    s = sc.nextShort();
    pw.println("s="+s);

    System.out.println("Enter a char: ");
    c = sc.next().charAt(0);
    pw.println("c="+c);

    System.out.println("Enter an int: ");
    i = sc.nextInt();
    pw.println("i="+i);

    System.out.println("Enter a long: ");
    l = sc.nextLong();
    pw.println("l="+l);

    System.out.println("Enter a float: ");
    f = sc.nextFloat();
    pw.println("f="+f);

    System.out.println("Enter a double: ");
    d = sc.nextDouble();
    pw.println("d="+d);

    System.out.println("Enter a String: ");
    sc.nextLine();
    st = sc.nextLine();
    pw.println("st="+st);

    sc.close();
  }
}