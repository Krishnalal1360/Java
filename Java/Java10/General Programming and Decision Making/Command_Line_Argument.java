import java.util.Scanner;
public class Command_Line_Argument{
  public static void main(String args[]) {
    boolean bool;
    byte b;
    short s;
    char c;
    int i;
    long l;
    float f;
    double d;
    String st, st1;
    args = new String[10];
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter boolean: ");
    bool=sc.nextBoolean();
    args[0]=Boolean.toString(bool);
    System.out.println("Enter byte: ");
    b=sc.nextByte();
    args[1]=Byte.toString(b);
    System.out.println("Enter short: ");
    s=sc.nextShort();
    args[2]=Short.toString(s);
    System.out.println("Enter character: ");
    c=sc.next().charAt(0);
    args[3]=Character.toString(c);
    System.out.println("Enter integer: ");
    i=sc.nextInt();
    args[4]=Integer.toString(i);
    System.out.println("Enter long: ");
    l=sc.nextLong();
    args[5]=Long.toString(l);
    System.out.println("Enter float: ");
    f=sc.nextFloat();
    args[6]=Float.toString(f);
    System.out.println("Enter double: ");
    d=sc.nextDouble();
    args[7]=Double.toString(d);
    System.out.println("Enter string: ");
    st=sc.next();
    args[8]=st;
    System.out.println("Enter strings: ");
    sc.nextLine();
    st1=sc.nextLine();
    args[9]=st1;
    System.out.println("args.length="+args.length);
    System.out.println("Boolean value is "+args[0]);
    System.out.println("Byte value is "+args[1]);
    System.out.println("Short value is "+args[2]);
    System.out.println("Character is "+args[3]);
    System.out.println("Integer value is "+args[4]);
    System.out.println("Long value is "+args[5]);
    System.out.println("Float value is "+args[6]);
    System.out.println("Double value is "+args[7]);
    System.out.println("String is "+args[8]);
    System.out.println("Strings are "+args[9]);
    System.out.println("Elements are: ");
    for(int j=0;j<args.length;j++){
      System.out.println(args[j]);
    }
    System.out.println("Elements are: ");
    for(String st2: args){
      System.out.println(st2);
    }
    sc.close();
  }
}