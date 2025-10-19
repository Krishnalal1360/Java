public class Call_byValue {

  private void dataTypes(boolean bool, byte b, short s, char c, int i, long l, float f, double d){
    bool = true;
    b = 10;
    s = 100;
    c = 'A';
    i = 1000;
    l = 10000;
    f = 10.01f;
    d = 100.001;
    System.out.println("bool="+bool);
    System.out.println("b="+b);
    System.out.println("s="+s);
    System.out.println("c="+c);
    System.out.println("i="+i);
    System.out.println("l="+l);
    System.out.println("f="+f);
    System.out.println("d="+d);
  }
  public static void main(String[] args) {
    boolean bool = false;
    byte b = 0;
    short s = 0;
    char c = '\u0000';
    int i = 0;
    long l = 0l;
    float f = 0.0f;
    double d = 0.0d;
    Call_byValue ob = new Call_byValue();
    ob.dataTypes(bool, b, s, c, i, l, f, d);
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