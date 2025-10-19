public class earlyOrStaticBinding {

  private void dataTypes(boolean bool, byte b, short s, char c, int i, long l, float f, double d) {
    bool=true;
    b=1;
    s=1;
    c='a';
    i=1;
    l=1l;
    f=1.0f;
    d=1.0d;
  }

  /*private void dataTypes(double d, float f, long l, int i, char c, short s, byte b, boolean bool) {
    bool=true;
    b=1;
    s=1;
    c='a';
    i=1;
    l=1l;
    f=1.0f;
    d=1.0d;
  }*/

  public static void main(String[] args) {
    boolean bool=false;
    byte b=0;
    short s=0;
    char c='\u0000';
    int i=0;
    long l=0l;
    float f=0.0f;
    double d=0.0d;
    System.out.println("\nBefore Call: ");
    System.out.println("bool="+bool);
    System.out.println("b="+b);
    System.out.println("s="+s);
    System.out.println("c="+c);
    System.out.println("i="+i);
    System.out.println("l="+l);
    System.out.println("f="+f);
    System.out.println("d="+d);
    earlyOrStaticBinding ob = new earlyOrStaticBinding();
    //static binding is used to check the actual and formal parameters datatype and order
    ob.dataTypes(bool, b, s, c, i, l, f, d);
    System.out.println("\nAfter Call: ");
    System.out.println("bool="+bool);
    System.out.println("b="+b);
    System.out.println("s="+s);
    System.out.println("c="+c);
    System.out.println("i="+i);
    System.out.println("l="+l);
    System.out.println("f="+f);
    System.out.println("d="+d);
  }
}