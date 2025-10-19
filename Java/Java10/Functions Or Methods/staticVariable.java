public class staticVariable {

  static private int a=0, b=0, c=0;
  private int d=0, e=0, f=0;

  static private void staticMethod(){
    System.out.println("\nInside staticMethod");
    a=2;
    b=2;
    c=2;
    System.out.println("a="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    staticVariable ob1 = new staticVariable();
    ob1.d=5;
    ob1.e=5;
    ob1.f=5;
    System.out.println("d="+ob1.d);
    System.out.println("e="+ob1.e);
    System.out.println("f="+ob1.f);
  }

  private void nonStaticMethod(){
    System.out.println("\nInside nonStaticMethod");
    a=3;
    b=3;
    c=3;
    System.out.println("a="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    d=6;
    e=6;
    f=6;
    System.out.println("d="+d);
    System.out.println("e="+e);
    System.out.println("f="+f);
  }

  public static void main(String[] args) {
    staticVariable ob = new staticVariable();
    System.out.println("\nOriginal Value");
    System.out.println("a="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    System.out.println("d="+ob.d);
    System.out.println("e="+ob.e);
    System.out.println("f="+ob.f);
    a=1;
    b=1;
    c=1;
    ob.d=4;
    ob.e=4;
    ob.f=4;
    System.out.println("\nInside main");
    System.out.println("a="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    System.out.println("d="+ob.d);
    System.out.println("e="+ob.e);
    System.out.println("f="+ob.f);
    staticMethod();
    ob.nonStaticMethod();
    System.out.println("\nInside main");
    System.out.println("a="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    System.out.println("d="+ob.d);
    System.out.println("e="+ob.e);
    System.out.println("f="+ob.f);
    System.out.println("\nOriginal Value");
    System.out.println("a="+a);
    System.out.println("b="+b);
    System.out.println("c="+c);
    System.out.println("d="+ob.d);
    System.out.println("e="+ob.e);
    System.out.println("f="+ob.f);
  }
}
